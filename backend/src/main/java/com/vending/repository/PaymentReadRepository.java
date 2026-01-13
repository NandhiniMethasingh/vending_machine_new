package com.vending.repository;

import com.vending.dto.PaymentResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;

@Repository
public class PaymentReadRepository {
    
    private final JdbcTemplate jdbcTemplate;
    
    @Autowired
    public PaymentReadRepository(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }
    
    public PaymentResponseDto findPaymentById(Integer paymentId) {
        String sql = """
            SELECT 
                p.pay_id as paymentId,
                p.pay_session_id as sessionId,
                p.pay_vm_mch_id as vmMchId,
                p.pay_order_id as orderId,
                p.pay_total_amount as totalAmount,
                p.pay_status as status,
                p.pay_payment_mode as paymentMode,
                p.pay_transaction_reference as transactionReference,
                p.pay_attempt_key as attemptKey,
                p.pay_gateway_payment_id as gatewayPaymentId,
                p.pay_gateway_response as gatewayResponse,
                p.pay_failure_reason as failureReason,
                p.pay_refund_amount as refundAmount,
                p.pay_refund_reference as refundReference,
                p.pay_retry_count as retryCount,
                p.pay_next_retry_at as nextRetryAt,
                p.pay_initiated_at as initiatedAt,
                p.pay_completed_at as completedAt,
                p.pay_last_verified_at as lastVerifiedAt,
                p.pay_created_at as createdAt,
                p.pay_updated_on as updatedOn
            FROM tb_payments p
            WHERE p.pay_id = ?
            """;
        
        List<PaymentResponseDto> payments = jdbcTemplate.query(sql, new Object[]{paymentId}, (rs, rowNum) -> {
            PaymentResponseDto payment = new PaymentResponseDto();
            payment.setPaymentId(rs.getInt("paymentId"));
            payment.setSessionId(rs.getString("sessionId"));
            payment.setVmMchId(rs.getInt("vmMchId"));
            payment.setOrderId(rs.getInt("orderId"));
            payment.setTotalAmount(rs.getBigDecimal("totalAmount"));
            payment.setStatus(rs.getInt("status"));
            payment.setPaymentMode(rs.getInt("paymentMode"));
            payment.setTransactionReference(rs.getString("transactionReference"));
            payment.setAttemptKey(rs.getString("attemptKey"));
            payment.setGatewayPaymentId(rs.getString("gatewayPaymentId"));
            payment.setGatewayResponse(rs.getString("gatewayResponse"));
            payment.setFailureReason(rs.getString("failureReason"));
            payment.setRefundAmount(rs.getBigDecimal("refundAmount"));
            payment.setRefundReference(rs.getString("refundReference"));
            payment.setRetryCount(rs.getInt("retryCount"));
            payment.setNextRetryAt(rs.getTimestamp("nextRetryAt") != null ? 
                rs.getTimestamp("nextRetryAt").toLocalDateTime() : null);
            payment.setInitiatedAt(rs.getTimestamp("initiatedAt") != null ? 
                rs.getTimestamp("initiatedAt").toLocalDateTime() : null);
            payment.setCompletedAt(rs.getTimestamp("completedAt") != null ? 
                rs.getTimestamp("completedAt").toLocalDateTime() : null);
            payment.setLastVerifiedAt(rs.getTimestamp("lastVerifiedAt") != null ? 
                rs.getTimestamp("lastVerifiedAt").toLocalDateTime() : null);
            payment.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            payment.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return payment;
        });
        
        return payments.isEmpty() ? null : payments.get(0);
    }
    
    public List<PaymentResponseDto> findPaymentsBySession(String sessionId) {
        String sql = """
            SELECT 
                p.pay_id as paymentId,
                p.pay_session_id as sessionId,
                p.pay_vm_mch_id as vmMchId,
                p.pay_order_id as orderId,
                p.pay_total_amount as totalAmount,
                p.pay_status as status,
                p.pay_payment_mode as paymentMode,
                p.pay_transaction_reference as transactionReference,
                p.pay_attempt_key as attemptKey,
                p.pay_gateway_payment_id as gatewayPaymentId,
                p.pay_gateway_response as gatewayResponse,
                p.pay_failure_reason as failureReason,
                p.pay_refund_amount as refundAmount,
                p.pay_refund_reference as refundReference,
                p.pay_retry_count as retryCount,
                p.pay_next_retry_at as nextRetryAt,
                p.pay_initiated_at as initiatedAt,
                p.pay_completed_at as completedAt,
                p.pay_last_verified_at as lastVerifiedAt,
                p.pay_created_at as createdAt,
                p.pay_updated_on as updatedOn
            FROM tb_payments p
            WHERE p.pay_session_id = ?
            ORDER BY p.pay_created_at DESC
            """;
        
        return jdbcTemplate.query(sql, new Object[]{sessionId}, (rs, rowNum) -> {
            PaymentResponseDto payment = new PaymentResponseDto();
            payment.setPaymentId(rs.getInt("paymentId"));
            payment.setSessionId(rs.getString("sessionId"));
            payment.setVmMchId(rs.getInt("vmMchId"));
            payment.setOrderId(rs.getInt("orderId"));
            payment.setTotalAmount(rs.getBigDecimal("totalAmount"));
            payment.setStatus(rs.getInt("status"));
            payment.setPaymentMode(rs.getInt("paymentMode"));
            payment.setTransactionReference(rs.getString("transactionReference"));
            payment.setAttemptKey(rs.getString("attemptKey"));
            payment.setGatewayPaymentId(rs.getString("gatewayPaymentId"));
            payment.setGatewayResponse(rs.getString("gatewayResponse"));
            payment.setFailureReason(rs.getString("failureReason"));
            payment.setRefundAmount(rs.getBigDecimal("refundAmount"));
            payment.setRefundReference(rs.getString("refundReference"));
            payment.setRetryCount(rs.getInt("retryCount"));
            payment.setNextRetryAt(rs.getTimestamp("nextRetryAt") != null ? 
                rs.getTimestamp("nextRetryAt").toLocalDateTime() : null);
            payment.setInitiatedAt(rs.getTimestamp("initiatedAt") != null ? 
                rs.getTimestamp("initiatedAt").toLocalDateTime() : null);
            payment.setCompletedAt(rs.getTimestamp("completedAt") != null ? 
                rs.getTimestamp("completedAt").toLocalDateTime() : null);
            payment.setLastVerifiedAt(rs.getTimestamp("lastVerifiedAt") != null ? 
                rs.getTimestamp("lastVerifiedAt").toLocalDateTime() : null);
            payment.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            payment.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return payment;
        });
    }
    
    public List<PaymentResponseDto> findPaymentsByOrder(Integer orderId) {
        String sql = """
            SELECT 
                p.pay_id as paymentId,
                p.pay_session_id as sessionId,
                p.pay_vm_mch_id as vmMchId,
                p.pay_order_id as orderId,
                p.pay_total_amount as totalAmount,
                p.pay_status as status,
                p.pay_payment_mode as paymentMode,
                p.pay_transaction_reference as transactionReference,
                p.pay_attempt_key as attemptKey,
                p.pay_gateway_payment_id as gatewayPaymentId,
                p.pay_gateway_response as gatewayResponse,
                p.pay_failure_reason as failureReason,
                p.pay_refund_amount as refundAmount,
                p.pay_refund_reference as refundReference,
                p.pay_retry_count as retryCount,
                p.pay_next_retry_at as nextRetryAt,
                p.pay_initiated_at as initiatedAt,
                p.pay_completed_at as completedAt,
                p.pay_last_verified_at as lastVerifiedAt,
                p.pay_created_at as createdAt,
                p.pay_updated_on as updatedOn
            FROM tb_payments p
            WHERE p.pay_order_id = ?
            ORDER BY p.pay_created_at DESC
            """;
        
        return jdbcTemplate.query(sql, new Object[]{orderId}, (rs, rowNum) -> {
            PaymentResponseDto payment = new PaymentResponseDto();
            payment.setPaymentId(rs.getInt("paymentId"));
            payment.setSessionId(rs.getString("sessionId"));
            payment.setVmMchId(rs.getInt("vmMchId"));
            payment.setOrderId(rs.getInt("orderId"));
            payment.setTotalAmount(rs.getBigDecimal("totalAmount"));
            payment.setStatus(rs.getInt("status"));
            payment.setPaymentMode(rs.getInt("paymentMode"));
            payment.setTransactionReference(rs.getString("transactionReference"));
            payment.setAttemptKey(rs.getString("attemptKey"));
            payment.setGatewayPaymentId(rs.getString("gatewayPaymentId"));
            payment.setGatewayResponse(rs.getString("gatewayResponse"));
            payment.setFailureReason(rs.getString("failureReason"));
            payment.setRefundAmount(rs.getBigDecimal("refundAmount"));
            payment.setRefundReference(rs.getString("refundReference"));
            payment.setRetryCount(rs.getInt("retryCount"));
            payment.setNextRetryAt(rs.getTimestamp("nextRetryAt") != null ? 
                rs.getTimestamp("nextRetryAt").toLocalDateTime() : null);
            payment.setInitiatedAt(rs.getTimestamp("initiatedAt") != null ? 
                rs.getTimestamp("initiatedAt").toLocalDateTime() : null);
            payment.setCompletedAt(rs.getTimestamp("completedAt") != null ? 
                rs.getTimestamp("completedAt").toLocalDateTime() : null);
            payment.setLastVerifiedAt(rs.getTimestamp("lastVerifiedAt") != null ? 
                rs.getTimestamp("lastVerifiedAt").toLocalDateTime() : null);
            payment.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            payment.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return payment;
        });
    }
    
    public PaymentResponseDto findPaymentByAttemptKey(String attemptKey) {
        String sql = """
            SELECT 
                p.pay_id as paymentId,
                p.pay_session_id as sessionId,
                p.pay_vm_mch_id as vmMchId,
                p.pay_order_id as orderId,
                p.pay_total_amount as totalAmount,
                p.pay_status as status,
                p.pay_payment_mode as paymentMode,
                p.pay_transaction_reference as transactionReference,
                p.pay_attempt_key as attemptKey,
                p.pay_gateway_payment_id as gatewayPaymentId,
                p.pay_gateway_response as gatewayResponse,
                p.pay_failure_reason as failureReason,
                p.pay_refund_amount as refundAmount,
                p.pay_refund_reference as refundReference,
                p.pay_retry_count as retryCount,
                p.pay_next_retry_at as nextRetryAt,
                p.pay_initiated_at as initiatedAt,
                p.pay_completed_at as completedAt,
                p.pay_last_verified_at as lastVerifiedAt,
                p.pay_created_at as createdAt,
                p.pay_updated_on as updatedOn
            FROM tb_payments p
            WHERE p.pay_attempt_key = ?
            LIMIT 1
            """;
        
        List<PaymentResponseDto> payments = jdbcTemplate.query(sql, new Object[]{attemptKey}, (rs, rowNum) -> {
            PaymentResponseDto payment = new PaymentResponseDto();
            payment.setPaymentId(rs.getInt("paymentId"));
            payment.setSessionId(rs.getString("sessionId"));
            payment.setVmMchId(rs.getInt("vmMchId"));
            payment.setOrderId(rs.getInt("orderId"));
            payment.setTotalAmount(rs.getBigDecimal("totalAmount"));
            payment.setStatus(rs.getInt("status"));
            payment.setPaymentMode(rs.getInt("paymentMode"));
            payment.setTransactionReference(rs.getString("transactionReference"));
            payment.setAttemptKey(rs.getString("attemptKey"));
            payment.setGatewayPaymentId(rs.getString("gatewayPaymentId"));
            payment.setGatewayResponse(rs.getString("gatewayResponse"));
            payment.setFailureReason(rs.getString("failureReason"));
            payment.setRefundAmount(rs.getBigDecimal("refundAmount"));
            payment.setRefundReference(rs.getString("refundReference"));
            payment.setRetryCount(rs.getInt("retryCount"));
            payment.setNextRetryAt(rs.getTimestamp("nextRetryAt") != null ? 
                rs.getTimestamp("nextRetryAt").toLocalDateTime() : null);
            payment.setInitiatedAt(rs.getTimestamp("initiatedAt") != null ? 
                rs.getTimestamp("initiatedAt").toLocalDateTime() : null);
            payment.setCompletedAt(rs.getTimestamp("completedAt") != null ? 
                rs.getTimestamp("completedAt").toLocalDateTime() : null);
            payment.setLastVerifiedAt(rs.getTimestamp("lastVerifiedAt") != null ? 
                rs.getTimestamp("lastVerifiedAt").toLocalDateTime() : null);
            payment.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            payment.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return payment;
        });
        
        return payments.isEmpty() ? null : payments.get(0);
    }
    
    public List<PaymentResponseDto> findPendingRetryPayments() {
        String sql = """
            SELECT 
                p.pay_id as paymentId,
                p.pay_session_id as sessionId,
                p.pay_vm_mch_id as vmMchId,
                p.pay_order_id as orderId,
                p.pay_total_amount as totalAmount,
                p.pay_status as status,
                p.pay_payment_mode as paymentMode,
                p.pay_transaction_reference as transactionReference,
                p.pay_attempt_key as attemptKey,
                p.pay_gateway_payment_id as gatewayPaymentId,
                p.pay_gateway_response as gatewayResponse,
                p.pay_failure_reason as failureReason,
                p.pay_refund_amount as refundAmount,
                p.pay_refund_reference as refundReference,
                p.pay_retry_count as retryCount,
                p.pay_next_retry_at as nextRetryAt,
                p.pay_initiated_at as initiatedAt,
                p.pay_completed_at as completedAt,
                p.pay_last_verified_at as lastVerifiedAt,
                p.pay_created_at as createdAt,
                p.pay_updated_on as updatedOn
            FROM tb_payments p
            WHERE p.pay_status = 2 
            AND p.pay_retry_count < 3
            AND (p.pay_next_retry_at IS NULL OR p.pay_next_retry_at <= NOW())
            ORDER BY p.pay_next_retry_at ASC
            """;
        
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            PaymentResponseDto payment = new PaymentResponseDto();
            payment.setPaymentId(rs.getInt("paymentId"));
            payment.setSessionId(rs.getString("sessionId"));
            payment.setVmMchId(rs.getInt("vmMchId"));
            payment.setOrderId(rs.getInt("orderId"));
            payment.setTotalAmount(rs.getBigDecimal("totalAmount"));
            payment.setStatus(rs.getInt("status"));
            payment.setPaymentMode(rs.getInt("paymentMode"));
            payment.setTransactionReference(rs.getString("transactionReference"));
            payment.setAttemptKey(rs.getString("attemptKey"));
            payment.setGatewayPaymentId(rs.getString("gatewayPaymentId"));
            payment.setGatewayResponse(rs.getString("gatewayResponse"));
            payment.setFailureReason(rs.getString("failureReason"));
            payment.setRefundAmount(rs.getBigDecimal("refundAmount"));
            payment.setRefundReference(rs.getString("refundReference"));
            payment.setRetryCount(rs.getInt("retryCount"));
            payment.setNextRetryAt(rs.getTimestamp("nextRetryAt") != null ? 
                rs.getTimestamp("nextRetryAt").toLocalDateTime() : null);
            payment.setInitiatedAt(rs.getTimestamp("initiatedAt") != null ? 
                rs.getTimestamp("initiatedAt").toLocalDateTime() : null);
            payment.setCompletedAt(rs.getTimestamp("completedAt") != null ? 
                rs.getTimestamp("completedAt").toLocalDateTime() : null);
            payment.setLastVerifiedAt(rs.getTimestamp("lastVerifiedAt") != null ? 
                rs.getTimestamp("lastVerifiedAt").toLocalDateTime() : null);
            payment.setCreatedAt(rs.getTimestamp("createdAt").toLocalDateTime());
            payment.setUpdatedOn(rs.getTimestamp("updatedOn") != null ? 
                rs.getTimestamp("updatedOn").toLocalDateTime() : null);
            return payment;
        });
    }
}
