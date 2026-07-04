<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>提案詳細 - 改善提案管理システム</title>
  <style>
    * { box-sizing: border-box; margin: 0; padding: 0; }
    body { font-family: 'Noto Sans JP', sans-serif; background: #f5f5f5; color: #333; }
    header {
      background: #1a3a5c;
      color: white;
      padding: 16px 32px;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    header h1 { font-size: 20px; font-weight: 500; }
    .container { max-width: 800px; margin: 24px auto; padding: 0 16px; }
    .card {
      background: white;
      border-radius: 6px;
      box-shadow: 0 1px 4px rgba(0,0,0,0.1);
      padding: 32px;
    }
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 24px;
      padding-bottom: 12px;
      border-bottom: 2px solid #1a3a5c;
    }
    .card-header h2 { font-size: 18px; }
    .status {
      display: inline-block;
      padding: 4px 14px;
      border-radius: 12px;
      font-size: 13px;
      font-weight: 500;
    }
    .status-未対応 { background: #ffebee; color: #c62828; }
    .status-検討中 { background: #fff8e1; color: #f57f17; }
    .status-採用   { background: #e8f5e9; color: #2e7d32; }
    .status-却下   { background: #f3f3f3; color: #757575; }
    .detail-grid {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 16px;
      margin-bottom: 24px;
    }
    .detail-item label {
      font-size: 12px;
      color: #888;
      font-weight: 500;
      display: block;
      margin-bottom: 4px;
    }
    .detail-item p {
      font-size: 14px;
      padding: 8px 0;
      border-bottom: 1px solid #eee;
    }
    .detail-section {
      margin-bottom: 20px;
    }
    .detail-section label {
      font-size: 12px;
      color: #888;
      font-weight: 500;
      display: block;
      margin-bottom: 6px;
    }
    .detail-section p {
      font-size: 14px;
      line-height: 1.7;
      background: #f9f9f9;
      padding: 12px;
      border-radius: 4px;
      border-left: 3px solid #1a3a5c;
      min-height: 60px;
    }
    .form-actions {
      display: flex;
      gap: 12px;
      justify-content: flex-end;
      margin-top: 32px;
      padding-top: 20px;
      border-top: 1px solid #eee;
    }
    .btn {
      padding: 10px 24px;
      border-radius: 4px;
      font-size: 14px;
      cursor: pointer;
      border: none;
      text-decoration: none;
      display: inline-block;
    }
    .btn-primary  { background: #2196F3; color: white; }
    .btn-primary:hover  { background: #1976D2; }
    .btn-danger   { background: #e53935; color: white; }
    .btn-danger:hover   { background: #b71c1c; }
    .btn-secondary { background: #f5f5f5; color: #333; border: 1px solid #ddd; }
    .btn-secondary:hover { background: #eee; }
  </style>
</head>
<body>

<header>
  <h1>🔧 改善提案管理システム</h1>
</header>

<div class="container">
  <div class="card">
    <div class="card-header">
      <h2>${proposal.title}</h2>
      <span class="status status-${proposal.status}">${proposal.status}</span>
    </div>

    <%-- 基本情報（グリッド表示） --%>
    <div class="detail-grid">
      <div class="detail-item">
        <label>提案番号</label>
        <p>${proposal.proposalNumber}</p>
      </div>
      <div class="detail-item">
        <label>提案日</label>
        <p>${proposal.proposalDate}</p>
      </div>
      <div class="detail-item">
        <label>提案者名</label>
        <p>${proposal.proposerName}</p>
      </div>
      <div class="detail-item">
        <label>部署名</label>
        <p>${proposal.department}</p>
      </div>
    </div>

    <%-- 詳細情報 --%>
    <div class="detail-section">
      <label>問題点・現状</label>
      <p>${proposal.currentProblem}</p>
    </div>

    <div class="detail-section">
      <label>改善案・対策</label>
      <p>${proposal.improvementPlan}</p>
    </div>

    <div class="detail-section">
      <label>期待される効果</label>
      <p>${proposal.expectedEffect}</p>
    </div>

    <div class="form-actions">
      <a href="${pageContext.request.contextPath}/proposals"
         class="btn btn-secondary">一覧に戻る</a>
      <a href="${pageContext.request.contextPath}/proposals/edit?id=${proposal.id}"
         class="btn btn-primary">編集</a>
      <form action="${pageContext.request.contextPath}/proposals/delete"
            method="post" style="display:inline;"
            onsubmit="return confirm('この提案を削除しますか？')">
        <input type="hidden" name="id" value="${proposal.id}">
        <button type="submit" class="btn btn-danger">削除</button>
      </form>
    </div>

  </div>
</div>

</body>
</html>
