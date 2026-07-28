package com.inovative.taxgap.entity;


import com.inovative.taxgap.eums.Severity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tax_rules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaxRule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String ruleName;

    private String description;

    @Column(nullable = false)
    private Boolean enabled;

    @Lob
    @Column(nullable = false)
    private String configurationJson;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Severity severity;
}
