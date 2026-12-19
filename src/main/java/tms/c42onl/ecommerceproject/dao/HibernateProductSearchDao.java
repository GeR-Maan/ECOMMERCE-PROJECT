//package tms.c42onl.ecommerceproject.dao;
//
//import jakarta.persistence.Query;
//import jakarta.persistence.criteria.CriteriaBuilder;
//import jakarta.persistence.criteria.CriteriaQuery;
//import jakarta.persistence.criteria.Predicate;
//import jakarta.persistence.criteria.Root;
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Repository;
//import tms.c42onl.ecommerceproject.entity.Product;
//import org.hibernate.query.Query;
//
//import java.util.ArrayList;
//import java.util.List;
package tms.c42onl.ecommerceproject.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import tms.c42onl.ecommerceproject.entity.Product;

import java.util.List;

// TODO: +
//@Repository
//public class HibernateProductSearchDao implements ProductSearchDao{
//    private static final Logger log = LoggerFactory.getLogger(HibernateProductSearchDao.class);
//    private final SessionFactory sessionFactory;
//    @Autowired
//    public HibernateProductSearchDao(SessionFactory sessionFactory) {
//        this.sessionFactory = sessionFactory;
//    }
//
//    @Override
//    public List<Product> searchByTitleAndCategory(String normalizedTitle, Long categoryId) {
//        log.trace("DAO: готовиться запрос в базу данных на поиск товаров (без текста поиска)");
//
//        Session session = sessionFactory.getCurrentSession();
//        CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
//        CriteriaQuery<Product> query = criteriaBuilder.createQuery(Product.class);
//        Root<Product> root = query.from(Product.class);
//
//        List<Predicate> predicates = new ArrayList<>();
//
//        // поиска по названию
//        if (normalizedTitle != null && !normalizedTitle.isEmpty()){
//            log.trace("DAO: добавление поиска по названию товара (без учёта регистра)");
//            String likePattern = "%" + normalizedTitle.toLowerCase() + "%";
//            Predicate titlePredicate = criteriaBuilder.like(criteriaBuilder.lower(root.get("title")),likePattern);
//            predicates.add(titlePredicate);
//        }
//        if (categoryId != null){
//            log.trace("DAO:  добавление фильтра по разделу");
//            Predicate categoryPredicate = criteriaBuilder.equal(root.get("category").get("id"),categoryId);
//            predicates.add(categoryPredicate);
//        }
//        if (!predicates.isEmpty()){
//            query.where(criteriaBuilder.and(predicates.toArray(new jakarta.persistence.criteria.Predicate[0])));
//        }
//        query.orderBy(criteriaBuilder.asc(root.get("id")));
//        return session.createQuery(query).getResultList();
//    }
//}
@Repository
public class HibernateProductSearchDao implements ProductSearchDao {
    private static final Logger log = LoggerFactory.getLogger(HibernateProductSearchDao.class);
    private final SessionFactory sessionFactory;

    @Autowired
    public HibernateProductSearchDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    @Override
    public List<Product> searchByTitleAndCategory(String normalizedTitle, Long categoryId) {
        log.trace("DAO: начало построения запроса");
        StringBuilder hql = new StringBuilder("SELECT p FROM Product p WHERE 1=1");

        //  по категории если categoryId не null
        boolean hasCategory = categoryId != null;
        if (hasCategory) {
            log.trace("DAO: добавление фильтра по разделу");
            hql.append(" AND p.category.id = :categoryId");
        }
        // по названию
        boolean hasTitle = normalizedTitle != null && !normalizedTitle.isEmpty();
        if (hasTitle) {
            log.trace("добавление поиска по названию товара (без учёта регистра)");
            hql.append(" AND lower(p.title) LIKE lower(concat('%', :title, '%'))");
        }

        // сортировка с пробелом в начале
        hql.append(" ORDER BY p.id ASC");
        Session session = sessionFactory.getCurrentSession();
        Query<Product> query = session.createQuery(hql.toString(), Product.class);

        if (hasCategory) {
            query.setParameter("categoryId", categoryId);
        }

        if (hasTitle) {
            query.setParameter("title", normalizedTitle);
        }
        log.trace("DAO: выполнение запроса");
        return query.getResultList();
    }
}