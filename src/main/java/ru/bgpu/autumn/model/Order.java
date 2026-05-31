package ru.bgpu.autumn.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime submissionDate; // Дата подачи
    private LocalDateTime repairDeadline; // Сроки ремонта
    private BigDecimal cost;             // Стоимость

    @Enumerated(EnumType.STRING)
    private OrderStatus status;          // Состояние заявки

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;           // Категория объекта

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;               // Клиент

    public Order() {}

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public LocalDateTime getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDateTime submissionDate) { this.submissionDate = submissionDate; }
    
    public LocalDateTime getRepairDeadline() { return repairDeadline; }
    public void setRepairDeadline(LocalDateTime repairDeadline) { this.repairDeadline = repairDeadline; }
    
    public BigDecimal getCost() { return cost; }
    public void setCost(BigDecimal cost) { this.cost = cost; }
    
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
}