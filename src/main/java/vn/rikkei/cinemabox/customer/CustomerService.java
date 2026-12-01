package vn.rikkei.cinemabox.customer;

import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.rikkei.cinemabox.common.ApiException;
import vn.rikkei.cinemabox.common.PageResponse;
import vn.rikkei.cinemabox.common.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        if (customerRepository.existsByEmail(request.email())) {
            throw new ApiException(HttpStatus.CONFLICT, "CONFLICT", "Email đã tồn tại");
        }

        Customer customer = new Customer();
        customer.setFullName(request.fullName());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());
        customer.setMemberLevel(request.memberLevel() == null ? "STANDARD" : request.memberLevel());
        return CustomerResponse.from(customerRepository.save(customer));
    }

    public CustomerResponse getById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng id=" + id));
        return CustomerResponse.from(customer);
    }

    public PageResponse<CustomerResponse> list(int page, int size, String memberLevel) {
        if (page < 0) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BAD_REQUEST", "page phải lớn hơn hoặc bằng 0");
        }
        if (size < 1 || size > 25) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BAD_REQUEST", "size phải từ 1 đến 25");
        }
        if (memberLevel != null && !memberLevel.equals("STANDARD") && !memberLevel.equals("GOLD")) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BAD_REQUEST", "memberLevel không hợp lệ");
        }

        PageRequest pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<Customer> customers = memberLevel == null
                ? customerRepository.findAll(pageable)
                : customerRepository.findByMemberLevel(memberLevel, pageable);
        return PageResponse.from(customers.map(CustomerResponse::from));
    }
}
