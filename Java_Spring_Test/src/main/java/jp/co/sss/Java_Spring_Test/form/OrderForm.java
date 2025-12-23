package jp.co.sss.Java_Spring_Test.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * 注文情報フォーム
 */
public class OrderForm {

    @NotBlank(message = "名前を入力してください")
    @Size(max = 50, message = "名前は50文字以内で入力してください")
    private String name;

    @NotBlank(message = "住所を入力してください")
    @Size(max = 200, message = "住所は200文字以内で入力してください")
    private String address;

    @Size(max = 100, message = "アパート名は100文字以内で入力してください")
    private String apartment;

    @NotBlank(message = "カード番号を入力してください")
    @Pattern(regexp = "^[0-9]{15}$", message = "カード番号は15桁の数字で入力してください")
    private String cardNumber;

    @NotBlank(message = "有効期限を入力してください")
    @Pattern(regexp = "^(0[1-9]|1[0-2])/[0-9]{2}$", message = "有効期限はMM/YY形式で入力してください")
    private String expiration;

    private Integer total;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getApartment() {
        return apartment;
    }

    public void setApartment(String apartment) {
        this.apartment = apartment;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getExpiration() {
        return expiration;
    }

    public void setExpiration(String expiration) {
        this.expiration = expiration;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }
}
