package com.kaizen.model;

import java.sql.Date;
import java.sql.Timestamp;

/**
 * 改善提案データを格納するモデルクラス
 */
public class Proposal {
    private int id;
    private String proposalNumber; // 提案番号
    private String title;          // タイトル
    private String currentProblem; // 問題点・現状
    private String improvementPlan;// 改善案・対策
    private String expectedEffect; // 期待される効果
    private String status;         // ステータス
    private String proposerName;   // 提案者名
    private String department;     // 部署名
    private Date proposalDate;     // 提案日
    private Timestamp createdAt;   // 登録日時

    // ゲッター・セッター
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getProposalNumber() { return proposalNumber; }
    public void setProposalNumber(String proposalNumber) { this.proposalNumber = proposalNumber; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCurrentProblem() { return currentProblem; }
    public void setCurrentProblem(String currentProblem) { this.currentProblem = currentProblem; }

    public String getImprovementPlan() { return improvementPlan; }
    public void setImprovementPlan(String improvementPlan) { this.improvementPlan = improvementPlan; }

    public String getExpectedEffect() { return expectedEffect; }
    public void setExpectedEffect(String expectedEffect) { this.expectedEffect = expectedEffect; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getProposerName() { return proposerName; }
    public void setProposerName(String proposerName) { this.proposerName = proposerName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Date getProposalDate() { return proposalDate; }
    public void setProposalDate(Date proposalDate) { this.proposalDate = proposalDate; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
