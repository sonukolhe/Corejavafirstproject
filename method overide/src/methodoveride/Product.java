package methodoveride;

public class Product {
private int productid;
private String productname;
private String productmodel;
private double productprice;

public int getProductid() {
	return productid;
}
public void setProductid(int productid) {
	this.productid = productid;
}
public String getProductname() {
	return productname;
}
public void setProductname(String productname) {
	this.productname = productname;
}
public String getProductmodel() {
	return productmodel;
}
public void setProductmodel(String productmodel) {
	this.productmodel = productmodel;
}
public double getProductprice() {
	return productprice;
}
public void setProductprice(double productprice) {
	this.productprice = productprice;
}
//@Override
public String toString() {
	return productid+""+productname;
	}
}
