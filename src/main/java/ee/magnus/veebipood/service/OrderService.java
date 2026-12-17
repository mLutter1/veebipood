package ee.magnus.veebipood.service;

import ee.magnus.veebipood.dto.EveryPayResponse;
import ee.magnus.veebipood.dto.ParcelMachine;
import ee.magnus.veebipood.dto.PaymentData;
import ee.magnus.veebipood.dto.PaymentLink;
import ee.magnus.veebipood.entity.Order;
import ee.magnus.veebipood.entity.Product;
import ee.magnus.veebipood.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    @Value("${everypay.username}")
    private String everyPayUsername;

    @Value("${everypay.secret}")
    private String everyPaySecret;

    public Order saveOrder(List<Product> products) {
        Order order = new Order();
        //order.setPerson(); <- hiljem autentimisega
        order.setCreated(new Date());
        order.setProducts(products);

        double sum = 0;
        for (Product product: products) {
            sum += product.getPrice().doubleValue();
        }
        // alumine on sama mis ülemine näeb lihtsalt ilusam välja
        //for (int i = 0; i < products.size(); i++) {
        //    sum += products.get(i).getPrice().doubleValue();
        //}

        order.setTotal(BigDecimal.valueOf(sum));
        return orderRepository.save(order);
    }

    public List<ParcelMachine> getParcelMachines(String country) {
        String url = "https://www.omniva.ee/locations.json";
        RestTemplate restTemplate = new RestTemplate(); // todo: bean blokis
        ParcelMachine[] body = restTemplate.exchange(url, HttpMethod.GET, null, ParcelMachine[].class).getBody();
        return Arrays.stream(body)
                .filter(e -> e.getA0_NAME().equals(country.toUpperCase()))
                .toList();

    }

    public PaymentLink makePayent(Long id, BigDecimal total) {
        String url = "https://igw-demo.every-pay.com/api/v4/payments/oneoff";
        RestTemplate restTemplate = new RestTemplate(); // todo: bean blokis

        PaymentData body = new PaymentData();
        body.setAccount_name("EUR3D1");
        body.setNonce("magn" + ZonedDateTime.now() + Math.random());
        body.setTimestamp(ZonedDateTime.now().toString());
        body.setAmount(total);
        body.setOrder_reference("mag" + id);
        body.setCustomer_url("http://err.ee"); // TOdo
        body.setApi_username(everyPayUsername);

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(everyPayUsername, everyPaySecret);
        headers.setContentType(MediaType.APPLICATION_JSON);


        HttpEntity bodyAndHeaders = new HttpEntity(body, headers);

        EveryPayResponse response = restTemplate.exchange(url, HttpMethod.POST, bodyAndHeaders, EveryPayResponse.class).getBody();

        PaymentLink paymentLink = new PaymentLink();
        paymentLink.setUrl(response.getPayment_link());
        return paymentLink;
    }
}
