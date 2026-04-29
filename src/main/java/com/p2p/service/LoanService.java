package com.p2p.service;

import com.p2p.domain.*;
import java.math.BigDecimal;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoanService {
    private static final Logger logger = LogManager.getLogger(LoanService.class);

    public Loan createLoan(Borrower borrower, BigDecimal amount) {
        logger.info("Menerima permintaan pinjaman sebesar: {}", amount);
        // =========================
        // VALIDASI UTAMA (TC-01)
        // =========================
        validateBorrower(borrower);
        validateAmount(amount);

        // Membuat objek loan baru
        Loan loan = new Loan();
        logger.debug("Objek Loan baru dibuat.");

        // =========================
        // LOGIC SEDERHANA (sementara)
        // =========================
        if (borrower.getCreditScore() >= 600) {
            logger.info("Credit score ({}) mencukupi. Menyetujui pinjaman.", borrower.getCreditScore());
            loan.approve();
        } else {
            logger.warn("Credit score ({}) rendah. Menolak pinjaman.", borrower.getCreditScore());
            loan.reject();
        }

        return loan;
    }

    private void validateBorrower(Borrower borrower) {
        logger.debug("Memulai validasi borrower...");
        if (!borrower.canApplyLoan()) {
            logger.error("Validasi gagal: Borrower belum terverifikasi KYC.");
            throw new IllegalArgumentException("Borrower not verified");
        }
        logger.debug("Validasi borrower berhasil.");
    }

    private void validateAmount(BigDecimal amount) {
        logger.debug("Memulai validasi jumlah pinjaman...");
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.error("Validasi gagal: Jumlah pinjaman ({}) harus lebih besar dari nol.", amount);
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        logger.debug("Validasi jumlah pinjaman berhasil.");
    }
}
