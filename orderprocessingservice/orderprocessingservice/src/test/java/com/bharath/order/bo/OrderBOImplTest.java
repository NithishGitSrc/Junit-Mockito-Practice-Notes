package com.bharath.order.bo;

import com.bharath.order.bo.exception.BOException;
import com.bharath.order.dao.OrderDAO;
import com.bharath.order.dto.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class OrderBOImplTest {

    public static final int ORDER_ID = 123;
    public static final int ZERO = 0;
    public static final int ONE = 1;
    private OrderBOImpl orderBOImpl;

    @Mock
    private OrderDAO orderDAO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        orderBOImpl = new OrderBOImpl();
        orderBOImpl.setDao(orderDAO);
    }

    @Test
    void placeOrderShouldCreateAnOrder() throws SQLException, BOException {
        Order order = new Order();
        when(orderDAO.create(order)).thenReturn(ONE);
        boolean result = orderBOImpl.placeOrder(order);
        assertTrue(result);
        verify(orderDAO).create(order);
    }

    @Test
    void placeOrderShouldNotCreateAnOrder() throws SQLException, BOException {
        Order order = new Order();
        when(orderDAO.create(order)).thenReturn(ZERO);
        boolean result = orderBOImpl.placeOrder(order);
        assertFalse(result);
        verify(orderDAO).create(order);
    }

    @Test
    void placeOrderShouldThrowBOException() throws SQLException, BOException {
        Order order = new Order();
        when(orderDAO.create(order)).thenThrow(SQLException.class);

        assertThrows(BOException.class, () -> orderBOImpl.placeOrder(order));
        verify(orderDAO).create(order);
    }


    @Test
    void cancelOrderShouldCancelTheOrder() throws SQLException, BOException {
        Order order = new Order();
        when(orderDAO.read(ORDER_ID)).thenReturn(order);
        when(orderDAO.update(order)).thenReturn(ONE);

        assertTrue(orderBOImpl.cancelOrder(ORDER_ID));

        verify(orderDAO).read(ORDER_ID);
        verify(orderDAO).update(order);

    }
    @Test
    void cancelOrderShouldNotCancelTheOrder() throws SQLException, BOException {
        Order order = new Order();
        when(orderDAO.read(ORDER_ID)).thenReturn(order);
        when(orderDAO.update(order)).thenReturn(ZERO);

        assertFalse(orderBOImpl.cancelOrder(ORDER_ID));

        verify(orderDAO).read(ORDER_ID);
        verify(orderDAO).update(order);

    }

    @Test
    void cancelOrderShouldThrowBOException() throws SQLException {

        Order order = new Order();
        when(orderDAO.read(ORDER_ID)).thenThrow(SQLException.class);

        assertThrows(BOException.class, ()->orderBOImpl.cancelOrder(ORDER_ID));

    }


}