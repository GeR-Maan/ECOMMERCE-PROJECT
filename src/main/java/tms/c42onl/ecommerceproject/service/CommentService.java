package tms.c42onl.ecommerceproject.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.CommentDao;
import tms.c42onl.ecommerceproject.dao.ProductDao;
import tms.c42onl.ecommerceproject.entity.Buyer;
import tms.c42onl.ecommerceproject.entity.Comment;
import tms.c42onl.ecommerceproject.entity.Product;
import tms.c42onl.ecommerceproject.exception.ProductNotFoundException;


@Service
public class CommentService {

    CommentDao commentDao;
    ProductDao productDao;
    private static final Logger log = LoggerFactory.getLogger(CommentService.class);

    @Transactional
    public Comment addComment(Long productId, String text){
        log.trace("Comment add: start, productId = {}", productId);
        Buyer buyer = currentBuyerProvider.get();
        log.trace("Comment add: buyer resolved, buyerId = {}", buyer.getId());
        Product product = productDao.findById(productId).
                orElseThrow(() -> new ProductNotFoundException(productId));
        log.trace("Comment add: Product found, productId = {}", productId);
        Comment saved = commentDao.save(new Comment(product, buyer, text.trim()));
        log.debug("Comment add success: id = {}, productId = {}", saved.getId(), productId);
        return saved;
    }
}
