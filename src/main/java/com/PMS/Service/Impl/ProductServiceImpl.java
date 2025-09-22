package com.PMS.Service.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.PMS.Repository.ProductRepository;
import com.PMS.Service.IProductService;
import com.PMS.entity.Product;
import com.PMS.model.*;
@Service
public class ProductServiceImpl implements IProductService{

	@Autowired
	ProductRepository productRepository;

	@Override
	public List<ProductDTO>searchAllProducts()
	{
		List<Product> productList = productRepository.findAll();
		List<ProductDTO> productDTOList = new ArrayList<>();
		
		productList.forEach(product-> {
			ProductDTO productDTO = new ProductDTO();
			BeanUtils.copyProperties(product, productDTO);
			productDTOList.add(productDTO);
		});
		
		return productDTOList;
	}
	
	
	
	@Override
	public ProductDTO searchProductById(Integer id) // return type is ProductDTO
	{
		Optional<Product> opt = productRepository.findById(id); //Optional is a container object that may or may not hold a value, reducing chances of NullPointerException.
		// GET FROM DATABSE 
		if(opt.isPresent())
		{
			Product product = opt.get(); // TAKE ACTUAL PRODUCT OF THAT ID: -> product = { productId=101, productName="Laptop", price=75000 }

			
			ProductDTO productDTO = new ProductDTO();// CREATE EMPTY DTO TO STORE :-> productDTO = { productId=null, productName=null }

			
			BeanUtils.copyProperties(product, productDTO); // Spring checks each field in product and copies values with same name + type into productDTO.
			return productDTO;
		}
		
		return null;
	}
	
	@Override
	public List<ProductDTO> searchProductsByManufacture(String manufacturer)
	{
		List<Product> productList = productRepository.findByManufacture(manufacturer);
		
		List<ProductDTO> productDTOList = new ArrayList<>();
		
	    
		productList.forEach(product -> {
			ProductDTO productDTO = new ProductDTO();
			BeanUtils.copyProperties(product, productDTO);
			
			productDTOList.add(productDTO);
			
		});
		
		return productDTOList;
	}
	
	
	public String addProduct(ProductDTO productDTO)
	{
		Product product = new Product();
		BeanUtils.copyProperties(productDTO, product);
		
		if(productRepository.existsById(product.getProductId()))
		{
			return "Product already existed()";
		}
		else {
			productRepository.save(product);
			return "Product is added to DataBase";
		}
	}
	

	@Override
	public ProductDTO updateProduct(ProductDTO productDTO) {
		Product product=new Product();
		BeanUtils.copyProperties(productDTO, product);
		if(productRepository.existsById(product.getProductId())) {
			productRepository.save(product);
			return productDTO;
		}else {
			
		return null;
		}
	}

	
	
	@Override
	public String deleteProductById(Integer id) {
		if(productRepository.existsById(id))
		{
			productRepository.deleteById(id);
			return "Product is deleted from DataBase";
		}else {
			
		return "Product Doesn't Exit";
		}
	}
	
	
	
	
}
