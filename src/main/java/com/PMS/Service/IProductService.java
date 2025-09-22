package com.PMS.Service;

import java.util.List;

import com.PMS.model.*;
public interface IProductService {

	
	List<ProductDTO> searchAllProducts();
	ProductDTO searchProductById(Integer id );
	List<ProductDTO> searchProductsByManufacture(String manufacture);
	String addProduct(ProductDTO productDTO);
	ProductDTO updateProduct(ProductDTO productDTO);
	String deleteProductById(Integer id);
	//ProductDTO is a model
}
