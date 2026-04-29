package com.p2p.service;

import com.p2p.domain.Borrower;
import com.p2p.domain.Loan;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoanServiceTest {
    private static final Logger logger = LogManager.getLogger(LoanServiceTest.class);

    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {
        logger.info("Memulai test: shouldRejectLoanWhenBorrowerNotVerified");

        // =====================================================
        // SCENARIO:
        // Borrower tidak terverifikasi (KYC = false)
        // Ketika borrower mengajukan pinjaman
        // Maka sistem harus menolak dengan melempar exception
        // =====================================================

        // =========================
        // Arrange (Initial Condition)
        // =========================
        logger.debug("Setup data borrower unverified...");
        Borrower borrower = new Borrower(false, 700);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        // =========================
        // Act & Assert (Action & Expected Result)
        // =========================
        logger.debug("Mengeksekusi createLoan dan mengharapkan exception...");
        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });

        logger.info("Test berhasil: Exception dilempar sesuai harapan.");
    }

    @Test
    void shouldRejectLoanWhenAmountIsZeroOrNegative() {
        logger.info("Memulai test: shouldRejectLoanWhenAmountIsZeroOrNegative");

        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();
        BigDecimal invalidAmount = BigDecimal.ZERO;

        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, invalidAmount);
        });

        logger.info("Test berhasil: Jumlah nol ditolak.");
    }

    @Test
    void shouldApproveLoanWhenCreditScoreHigh() {
        logger.info("Memulai test: shouldApproveLoanWhenCreditScoreHigh");

        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        Loan loan = loanService.createLoan(borrower, amount);

        assertEquals(Loan.Status.APPROVED, loan.getStatus());
        logger.info("Test berhasil: Pinjaman disetujui untuk score tinggi.");
    }

    @Test
    void shouldRejectLoanWhenCreditScoreLow() {
        logger.info("Memulai test: shouldRejectLoanWhenCreditScoreLow");

        Borrower borrower = new Borrower(true, 500);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        Loan loan = loanService.createLoan(borrower, amount);

        assertEquals(Loan.Status.REJECTED, loan.getStatus());
        logger.info("Test berhasil: Pinjaman ditolak untuk score rendah.");
    }
}
