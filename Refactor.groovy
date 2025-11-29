/**
 * REFACETOR VỀ TÊN GỌI
 * giúp code dễ đọc và hiểu hơn
 * Tách các phần logic thành các hàm riêng biệt
 * Giảm sự lặp lại của code
 * REFACETOR BÊN TRONG HÀM
 * giảm lặp, giảm rối, tách cho dễ hiểu
 * Giữ nguyên chức năng ban đầu
 * REFACTOR IF/ELSE ĐIỀU KIỆN,FLOW
 * làm code dễ đọc hơn
 * tránh lặp code
 *REFACTOR CẤU TRÚC DỮ LIỆU & OBJECTS
 * tổ chức dữ liệu tốt hơn
 * làm code dễ bảo trì và mở rộng
 * giữ nguyên chức năng ban đầu
 *REFACTOR MODULES/ FILE/ CLASS
 * tách code thành các phần riêng biệt
 * giúp code dễ quản lý và bảo trì hơn
 *REFACTOR DEPENDENCIES
 * giảm sự phụ thuộc giữa các phần của code
 * làm code dễ test và bảo trì hơn

**/ 


const product_type_discount = {
    electronic: 0.10,
    clothing: 0.20,
    food: 0.05
}

const bulk_discount = {
    threshold: 10,
    amount: 5
}

const member_discount = 10;

function applyTypeDiscount(basePrice, type) {
    const discountRate = product_type_discount[type] || 0;
    return basePrice * (1 - discountRate);
}

function calculator(product){
    const{
        price: basePrice,
        type,
        quantity,
        isMember
    } = product;
    let finalPrice = applyTypeDiscount(basePrice, type);

    if (quantity >= bulk_discount.threshold) {
        finalPrice -= bulk_discount.amount;
    }
    if (isMember) {
        finalPrice -= member_discount;
    }
    return finalPrice;
}
