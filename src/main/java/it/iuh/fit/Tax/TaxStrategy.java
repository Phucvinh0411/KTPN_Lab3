package it.iuh.fit.Tax;


//Strategy Pattern: Tính thuế cho các loại sách
//Tách biệt logic tính thuế tùy theo danh mục sách (sách giáo khoa, sách ngoại văn) để dễ dàng thêm mới luật thuế sau này.

public interface TaxStrategy {
	double calculateTax(double price);
}
