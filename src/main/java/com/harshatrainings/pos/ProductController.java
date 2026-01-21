package com.harshatrainings.pos;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ProductController {

    List<Product> productList = new ArrayList<>();

    @PostConstruct
    public void initProducts(){
        productList.add(new Product(1,"prd1",10.0));
        productList.add(new Product(2,"prd2",20.0));
        productList.add(new Product(3,"prd3",30.0));
        productList.add(new Product(4,"prd4",40.0));
        productList.add(new Product(5,"prd5",50.0));
    }

    @RequestMapping({"/","/products"})
    public ModelAndView listProducts(){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("productList",productList);
        modelAndView.setViewName("listProducts");
        return modelAndView;
    }

    @RequestMapping("/addprodcut")
    public String productForm(){
        return "addprodcut";
    }

    @RequestMapping(value = "/save",method = RequestMethod.POST)
    public  ModelAndView addProduct(Product p){
        ModelAndView modelAndView = new ModelAndView();
        productList.add(p);
        modelAndView.addObject("productList",productList);
        modelAndView.setViewName("listProducts");
        return modelAndView;
    }

    @RequestMapping("/update/{id}")
    public ModelAndView updateProduct(@PathVariable Integer id){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("prod",productList.get(id-1));
        modelAndView.setViewName("addprodcut");
        return modelAndView;
    }

    @RequestMapping("/delete")
    public ModelAndView deleteProduct(@RequestParam Integer id){
        ModelAndView modelAndView = new ModelAndView();
        productList.remove(id-1);
        modelAndView.addObject("productList",productList);
        modelAndView.setViewName("listProducts");
        return modelAndView;
    }

}
