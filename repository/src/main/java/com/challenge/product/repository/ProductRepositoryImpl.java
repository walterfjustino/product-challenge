package com.challenge.product.repository;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import com.challenge.product.dto.ProductDTO;
import com.challenge.product.exception.NotFoundException;
import com.challenge.product.exception.ReadFileException;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {

  private final FileUtils fileUtils;

  @Override
  public ProductDTO findById(String id) {
    try {
      List<ProductDTO> products = fileUtils.loadGeneratedFile();
      
      return products.stream()
          .filter(product -> id.equals(product.id()))
          .findFirst()
          .orElseThrow(NotFoundException::new );
    } catch (IOException | URISyntaxException | ReadFileException ex) {
      throw new ReadFileException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao ler arquivo de produtos", ex);
    }
  }

  @Override
  public ProductDTO findByName(String name) {
    try {
      List<ProductDTO> products = fileUtils.loadGeneratedFile();
      
      return products.stream()
          .filter(product -> product.name().toLowerCase().contains(name.toLowerCase()))
          .findFirst()
          .orElseThrow(NotFoundException::new );
    } catch (IOException | URISyntaxException | ReadFileException ex) {
      throw new ReadFileException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao ler arquivo de produtos", ex);
    }
  }

  @Override
  public List<ProductDTO> findByNameContaining(String name) {
    try {
      List<ProductDTO> products = fileUtils.loadGeneratedFile();
      
      return products.stream()
          .filter(product -> product.name().toLowerCase().contains(name.toLowerCase()))
          .toList();
    } catch (IOException | URISyntaxException | ReadFileException ex) {
      throw new ReadFileException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao ler arquivo de produtos", ex);
    }
  }

  @Override
  public List<ProductDTO> findAll() {
    try {
      return fileUtils.loadGeneratedFile();
    } catch (IOException | URISyntaxException | ReadFileException ex) {
      throw new ReadFileException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao ler arquivo de produtos", ex);
    }
  }
}
