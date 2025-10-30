package com.newWebAPP.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import com.newWebAPP.helper.SendOTP;

/**
 * Servlet implementation class SendOTPservlet
 */
@WebServlet("/SendOTPservlet")
public class SendOTPservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SendOTPservlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = request.getParameter("Email");

        String otp = SendOTP.Veri_OTP(email);

        if (otp == null) {
            response.getWriter().println("❌ Failed to send OTP. Try again.");
            return;
        }

        request.getSession().setAttribute("otp", otp);
        
        response.sendRedirect("Verify_OTP.jsp");
	}

}
