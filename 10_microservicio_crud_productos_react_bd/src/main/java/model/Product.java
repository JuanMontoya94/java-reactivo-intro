package model;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(value="products")
public class Product implements Persistable<Integer>{
	
	@Id
	@Column(value="codProduct")
	private int codProduct;
	private String name;
	private String category;
	private double price;
	private int stock;
	@Transient
	private boolean isNeww;
	@Override
	public Integer getId() {
		return codProduct;
	}
	@Override
	public boolean isNew() {
		return isNeww;
	}
}
