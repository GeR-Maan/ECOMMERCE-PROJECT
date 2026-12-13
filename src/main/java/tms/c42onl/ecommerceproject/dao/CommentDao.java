package tms.c42onl.ecommerceproject.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;
import tms.c42onl.ecommerceproject.dto.CommentView;
import tms.c42onl.ecommerceproject.entity.Buyer;
import tms.c42onl.ecommerceproject.entity.Comment;
import tms.c42onl.ecommerceproject.entity.Product;

import java.util.List;

@Repository
public class CommentDao {

    private final SessionFactory sessionFactory;

    private Session session() {
        return sessionFactory.getCurrentSession();
    }

    public CommentDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }


    public boolean productExists(Long productId) {
        return session().createQuery("select count(p) from Product p where p.id = :productId", Long.class)
                .setParameter("id", productId)
                .getSingleResult() > 0;
    }

    public boolean buyerExists(Long buyerId) {
        return session().createQuery("select count(b) from Buyer b where b.id = :buyerId", Long.class)
                .setParameter("Id", buyerId)
                .getSingleResult() > 0;
    }

    public Long save(Long productId, Long buyerId, String text) {
        Session session = session();
        Comment comment = new Comment(
                session.getReference(Product.class, productId),
                session.getReference(Buyer.class, buyerId),
                text);
        session.persist(comment);
        return comment.getId();
    }

    public List<CommentView> findByProductId(Long productId) {
        return session()
                .createQuery("""
                    select new tms.c42onl.ecommerceproject.dto.CommentView(
                        c.id, b.authorName, c.text, c.createdAt)
                    from Comment c
                    join c.buyer b
                    where c.product.id = :productId
                    order by c.createdAt desc, c.id desc
                    """, CommentView.class)
                .setParameter("productId", productId)
                .getResultList();
    }
}
