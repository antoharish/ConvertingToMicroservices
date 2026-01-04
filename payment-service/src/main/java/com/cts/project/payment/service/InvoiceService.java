package com.cts.project.payment.service;

import com.cts.project.payment.model.Invoice;
import com.cts.project.payment.model.Payment;
import com.cts.project.payment.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public Invoice generateInvoice(Payment payment) {
        Invoice invoice = new Invoice();
        invoice.setUserId(payment.getUserId());
        invoice.setTotalAmount(payment.getAmount());
        invoice.setTimestamp(LocalDateTime.now());
        return invoiceRepository.save(invoice);
    }
}


