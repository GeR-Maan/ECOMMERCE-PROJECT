package tms.c42onl.ecommerceproject.dao;

import org.hibernate.SessionFactory;
import tms.c42onl.ecommerceproject.entity.Comment;

import java.util.List;

public class CommentDao {

    private final SessionFactory sessionFactory;

    public CommentDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Comment save(Comment comment){
        sessionFactory.getCurrentSession().persist(comment);
        return comment;
    }

    public List<Comment> findByProductId(){
        return sessionFactory.getCurrentSession()
                .createQuery("""
                    select comment from Comment comment
                    join fetch comment.buyer
                    where comment.product.id = :productId
                    order by comment.createdAt desc
                    """,Comment.class)
                .setParameter("productId",productId)
                .getResultList();
    }
}
