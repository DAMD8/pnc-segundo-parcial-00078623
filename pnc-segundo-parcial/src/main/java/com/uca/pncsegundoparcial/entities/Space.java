package com.uca.pncsegundoparcial.entities;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "space")
@Data
@Builder // Patron de diseño Builder
@NoArgsConstructor // Constructor sin argumentos
@AllArgsConstructor // Constructor con todos nuestros atributos
public class Space {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private id;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private int level;

    @Column(name = "type")
    private String type;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "pricePerHour")
    private BigDecimal pricePerHour;

    @Column(name = "available")
    private Boolean available;

    @Column(name = "floor")
    private Integer floor;

    @Column(name = "amenities")
    private String amenities;
}