package com.kaizen.servlet;

import com.kaizen.dao.ProposalDao;
import com.kaizen.model.Proposal;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * 改善提案一覧を表示するServlet
 */
@WebServlet("/proposals")
public class ProposalListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ProposalDao dao = new ProposalDao();

        try {
            // 全件取得してリクエストにセット
            List<Proposal> proposals = dao.findAll();
            request.setAttribute("proposals", proposals);

            // 一覧JSPへ転送
            request.getRequestDispatcher("/WEB-INF/jsp/list.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("データベースエラー", e);
        }
    }
}
