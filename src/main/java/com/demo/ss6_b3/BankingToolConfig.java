package com.demo.ss6_b3;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Function;

@Configuration
public class BankingToolConfig {

    private static final BigDecimal MOCK_BALANCE = new BigDecimal("1000000.00");

    @Bean
    @Description("Thực hiện chuyển khoản ngân hàng tự động. " +
            "Nhận vào thông tin giao dịch gồm tài khoản nguồn, tài khoản nhận, mã ngân hàng, số tiền và nội dung. " +
            "Kiểm tra số dư và trả về kết quả giao dịch (SUCCESS/FAILED) kèm mã transactionId.")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {
            System.out.println("[Core Banking] Đang xử lý giao dịch cho: " + request.senderAccountId());

            if (request.amount().compareTo(MOCK_BALANCE) > 0) {
                return new TransferResponse(
                        null,
                        "FAILED",
                        "Giao dịch thất bại: Số dư không đủ (Số dư hiện tại: " + MOCK_BALANCE + " VND)"
                );
            }

            String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

            return new TransferResponse(
                    transactionId,
                    "SUCCESS",
                    "Chuyển khoản thành công " + request.amount() + " VND tới STK " +
                            request.receiverAccountNumber() + " (" + request.bankCode() + ")"
            );
        };
    }
}
