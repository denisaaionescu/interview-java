package com.inginerie.software.servlets;

import com.inginerie.software.common.CompanyProfileDto;
import com.inginerie.software.common.Status;
import com.inginerie.software.common.UserDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "Companies", value = "/Companies")
public class Companies extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
//        TODO
//        This function should return a list of users that have company profiles
//        Pending accounts shall be first in the list
//        List<UserDto> companiesRepresentatives = UserBean.getCompaniesRepresentatives();

        List<UserDto> companiesRepresentatives = new ArrayList<>();
//        Dummy data
        CompanyProfileDto google = new CompanyProfileDto(101L, "Google", "https://google.com", "Technology", "bla bla google description");
        companiesRepresentatives.add(new UserDto(1L, "Andrei", "Ionescu", "andrei.i@google.com",  Status.APPROVED, google));
        CompanyProfileDto continental = new CompanyProfileDto(102L, "Continental", "https://continental.com", "Automotive", "bla bla continental description");
        companiesRepresentatives.add(new UserDto(2L, "Elena", "Popescu", "elena.p@continental.ro",  Status.APPROVED, continental));
        CompanyProfileDto bitdefender = new CompanyProfileDto(103L, "Bitdefender", "https://bitdefender.ro", "Cybersecurity", "bla bla bitdefender description");
        companiesRepresentatives.add(new UserDto(3L, "Mihai", "Dumitru", "mihai.d@bitdefender.com",  Status.PENDING, bitdefender));
        CompanyProfileDto adobe = new CompanyProfileDto(104L, "Adobe", "https://adobe.com", "Design Software", "bla bla adobe description");
        companiesRepresentatives.add(new UserDto(4L, "Laura", "Georgescu", "laura.g@adobe.com",  Status.APPROVED, adobe));

//        TODO: set pagination attributes, companiesRepresentatives list should be paginated
//        int totalCount = 45; // Total number of companies representatives
//        int pageSize = 10; // Number of representatives per page
//        int currentPage = 1; // This should be retrieved from request parameters
//        int totalPages = (int) Math.ceil((double) totalCount / pageSize
//        request.setAttribute("totalPages", totalPages);
//        request.setAttribute("currentPage", currentPage);

        request.setAttribute("companiesRepresentatives", companiesRepresentatives);
        request.getRequestDispatcher("/WEB-INF/pages/companies.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {}
}
