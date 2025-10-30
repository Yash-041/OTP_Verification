package com.newWebAPP.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class Verify_OTPservlet
 */
@WebServlet("/Verify_OTPservlet")
public class Verify_OTPservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Verify_OTPservlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
				String inputOtp = request.getParameter("otp");
		        String sessionOtp = (String) request.getSession().getAttribute("otp");

		        response.setContentType("text/html"); 
		        
		        if (sessionOtp != null && sessionOtp.equals(inputOtp)) {
		            response.getWriter().println("<h1>✅ OTP Verified Successfully!</h1>");
		            request.getSession().removeAttribute("otp");} else {
		            response.getWriter().println("<h1>❌ Invalid OTP or session expired. Try again.</h1>");
		        }
	}

}
