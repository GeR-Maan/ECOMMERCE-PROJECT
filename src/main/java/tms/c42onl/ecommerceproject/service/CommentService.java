package tms.c42onl.ecommerceproject.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.controller.CommentForm;
import tms.c42onl.ecommerceproject.dao.CommentDao;
import tms.c42onl.ecommerceproject.dao.ProductDao;
import tms.c42onl.ecommerceproject.entity.Buyer;
import tms.c42onl.ecommerceproject.entity.Comment;
import tms.c42onl.ecommerceproject.entity.Product;
import tms.c42onl.ecommerceproject.exception.BuyerNotFoundException;
import tms.c42onl.ecommerceproject.exception.InvalidCommentException;
import tms.c42onl.ecommerceproject.exception.ProductNotFoundException;

import java.util.List;


@Service
public class CommentService {

    private final CommentDao commentDao;
    private static final Logger log = LoggerFactory.getLogger(CommentService.class);

    public CommentService(CommentDao commentDao) {
        this.commentDao = commentDao;
    }

    @Transactional
    public Long addComment(Long productId, Long buyerId, String text) {
        log.trace("Comment add: checking buyer, buyerId={}", buyerId);
        if (!commentDao.buyerExists(buyerId)) {
            log.debug("Comment add result: REJECTED, reason=BUYER_NOT_FOUND, buyerId = {}", buyerId);
            throw new BuyerNotFoundException();
        }

        log.trace("Comment add: checking product, productId={}", productId);
        if (!commentDao.productExists(productId)) {
            log.debug("Comment add result: REJECTED, reason=PRODUCT_NOT_FOUND, productId = {}", productId);
            throw new ProductNotFoundException();
        }
        log.trace("Comment add: checking text, productId={}", productId);
        if (text == null || text.isEmpty()) {
            log.debug("Comment add result: REJECTED, reason=EMPTY_TEXT, productId = {}", productId);
            throw new InvalidCommentException("Комментарий не может быть пустым");
        }
        if (text.length() > 1000) {
            log.debug("Comment add result: REJECTED, reason=TOO_LONG_TEXT, productId={}", productId);
            throw new InvalidCommentException("Комментарий не может быть длиннее 1000 символов");
        }
        log.trace("Comment add: saving, productId={}", productId);
        Long id = commentDao.save(productId, buyerId, text);

        log.debug("Comment add result: SAVED, productId={}, buyerId={}", productId, buyerId);
        return id;
    }

    @Transactional
    public List<CommentForm> getComments(Long productId) {
        log.trace("Comment load: started, productId={}", productId);
        List<CommentForm> comments = commentDao.findByProductId(productId);
        log.debug("Comments loaded: productId={}, count={}", productId, comments.size());
        return comments;
    }

}
