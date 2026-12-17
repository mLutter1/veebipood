package ee.magnus.veebipood.service;

import ee.magnus.veebipood.dto.supplier.BothSupplierProducts;
import ee.magnus.veebipood.dto.supplier.Supplier1Product;
import ee.magnus.veebipood.dto.supplier.Supplier2Product;
import ee.magnus.veebipood.dto.supplier.Supplier2Response;
import ee.magnus.veebipood.mapper.SupplierMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierMapper supplierMapper;

    //List<Supplier1Product> list = new ArrayList<>(List.of(new Supplier1Product(), new Supplier1Product()));
    //Supplier1Product[] array = {new Supplier1Product(), new Supplier1Product()};

    //public void suvalineFunktsioonEtSaaksListiJaArraydVaadata() {
    //    list.getFirst();
    //    int length = array.length;
    //}



    public List<BothSupplierProducts> getProductsFromBothSuppliers() {
        List<BothSupplierProducts> products = new ArrayList<>();
        products.addAll(getProductFromSupplier1().stream()
                .map(e -> supplierMapper.supplier1ProductToBothSupplierProducts(e))
                .toList());
        products.addAll(getProductFromSupplier2().stream()
                .map(e -> supplierMapper.supplier2ProductToBothSupplierProducts(e))
                .toList());
        return products;
    }

    public List<Supplier1Product> getProductFromSupplier1() {
        String url = "https://fakestoreapi.com/products";
        RestTemplate restTemplate = new RestTemplate(); // todo: bean blokis
        Supplier1Product[] body = restTemplate.exchange(url, HttpMethod.GET, null, Supplier1Product[].class).getBody();
        return Arrays.stream(body)
                .filter(e -> e.getRating().getRate() > 4.0)
                .peek(e -> e.setRetailPrice(e.getPrice()*1.3))
                .toList();

        // Stream on sama mis for tsükkel lihtsalt näeb parem välja
        //List<Supplier1Product> updatedList = new ArrayList<>();
        //for (Supplier1Product supplier1Product: body) {
        //    if (supplier1Product.getRating().getRate() > 4.0) {
        //        supplier1Product.setRetailPrice(supplier1Product.getPrice()*1.3);
        //        updatedList.add(supplier1Product);
        //    }
        //}
        //return updatedList;
    }
        public List<Supplier2Product> getProductFromSupplier2() {
            String url = "https://dummyjson.com/products";
            RestTemplate restTemplate = new RestTemplate(); // todo: bean blokis
            Supplier2Response body = restTemplate.exchange(url, HttpMethod.GET, null, Supplier2Response.class).getBody();
            return body.getProducts().stream()
                    .filter(e -> e.getRating() > 4.0)
                    .peek(e -> e.setRetailPrice(e.getPrice()*1.3))
                    .toList();
        }
}
