public class ShippingService {

    //3.2. Behavior Methods
    //Tạo vận đơn
    public String generateWaybill(Customer cust) {
        //Kiểm tra Customer null
        if (cust == null) {
            throw new IllegalArgumentException("Thiếu thông tin địa chỉ: Khách hàng không tồn tại!");
        }

        //Kiểm tra Address null
        if (cust.getAddress() == null) {
            throw new IllegalArgumentException("Thiếu thông tin địa chỉ: Địa chỉ giao hàng bị null!");
        }

        //Kiểm tra city null hoặc rỗng
        String city = cust.getAddress().getCity();
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("Thiếu thông tin địa chỉ: Thành phố không được để trống!");
        }

        //Tất cả hợp lệ → tạo vận đơn
        return "Ship to: " + city;
    }

    //Main
    public static void main(String[] args) {
        ShippingService service = new ShippingService();

        System.out.println("===== KIỂM TRA IN VẬN ĐƠN =====");

        //Test 1: Bình thường — đầy đủ thông tin
        System.out.println("\n--- Test 1: Đầy đủ thông tin ---");
        try {
            Customer cust1 = new Customer("Nguyễn Văn A", new Address("Hà Nội"));
            System.out.println(service.generateWaybill(cust1));
        } catch (IllegalArgumentException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }

        //Test 2: Customer = null
        System.out.println("\n--- Test 2: Customer = null ---");
        try {
            System.out.println(service.generateWaybill(null));
        } catch (IllegalArgumentException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }

        //Test 3: Address = null
        System.out.println("\n--- Test 3: Address = null ---");
        try {
            Customer cust3 = new Customer("Trần Thị B", null);
            System.out.println(service.generateWaybill(cust3));
        } catch (IllegalArgumentException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }

        //Test 4: City = chuỗi rỗng ""
        System.out.println("\n--- Test 4: City = chuỗi rỗng ---");
        try {
            Customer cust4 = new Customer("Lê Văn C", new Address(""));
            System.out.println(service.generateWaybill(cust4));
        } catch (IllegalArgumentException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }

        //Test 5: City = khoảng trắng "   "
        System.out.println("\n--- Test 5: City = khoảng trắng ---");
        try {
            Customer cust5 = new Customer("Phạm Thị D", new Address("   "));
            System.out.println(service.generateWaybill(cust5));
        } catch (IllegalArgumentException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }

        //Test 6: City = null
        System.out.println("\n--- Test 6: City = null ---");
        try {
            Customer cust6 = new Customer("Hoàng Văn E", new Address(null));
            System.out.println(service.generateWaybill(cust6));
        } catch (IllegalArgumentException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
}