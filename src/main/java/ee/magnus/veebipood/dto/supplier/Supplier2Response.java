package ee.magnus.veebipood.dto.supplier;

import lombok.Data;

import java.util.ArrayList;

@Data
public class Supplier2Response {
    private ArrayList<Supplier2Product> products;
    private int total;
    private int skip;
    private int limit;
}
