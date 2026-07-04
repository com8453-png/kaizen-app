package com.kaizen.servlet;

import com.kaizen.dao.ProposalDao;
import com.kaizen.model.Proposal;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

/**
 * 新規提案登録Servlet
 * GET  → 登録フォーム画面を表示
 * POST → フォームデータを受け取りDBに保存
 */
@WebServlet("/proposals/new")
public class ProposalNewServlet extends HttpServlet {

    // GETリクエスト：フォーム画面を表示
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/jsp/new.jsp")
               .forward(request, response);
    }

    // POSTリクエスト：フォームデータを受け取りDBに保存
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 文字コードをUTF-8に設定（日本語文字化け防止）
        request.setCharacterEncoding("UTF-8");

        // フォームの入力値を取得
        Proposal p = new Proposal();
        p.setProposalNumber(request.getParameter("proposalNumber"));
        p.setTitle(request.getParameter("title"));
        p.setCurrentProblem(request.getParameter("currentProblem"));
        p.setImprovementPlan(request.getParameter("improvementPlan"));
        p.setExpectedEffect(request.getParameter("expectedEffect"));
        p.setStatus(request.getParameter("status"));
        p.setProposerName(request.getParameter("proposerName"));
        p.setDepartment(request.getParameter("department"));

        // 日付の変換（文字列 → SQL日付型）
        String dateStr = request.getParameter("proposalDate");
        if (dateStr != null && !dateStr.isEmpty()) {
            p.setProposalDate(Date.valueOf(dateStr));
        }

        try {
            new ProposalDao().insert(p);
            // 登録成功後は一覧画面にリダイレクト（別URLへ転送）
            response.sendRedirect(request.getContextPath() + "/proposals");
        } catch (SQLException e) {
            throw new ServletException("登録エラー", e);
        }
    }
}
