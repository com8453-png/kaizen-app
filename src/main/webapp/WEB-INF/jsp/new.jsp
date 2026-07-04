<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ja">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>新規提案登録 - 改善提案管理システム</title>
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
    .card h2 { font-size: 18px; margin-bottom: 24px; padding-bottom: 12px; border-bottom: 2px solid #1a3a5c; }
    .form-group { margin-bottom: 20px; }
    .form-group label {
      display: block;
      font-size: 13px;
      font-weight: 500;
      margin-bottom: 6px;
      color: #555;
    }
    .form-group label .required {
      color: #e53935;
      margin-left: 4px;
    }
    .form-control {
      width: 100%;
      padding: 10px 12px;
      border: 1px solid #ddd;
      border-radius: 4px;
      font-size: 14px;
      font-family: inherit;
      transition: border-color 0.2s;
    }
    .form-control:focus {
      outline: none;
      border-color: #2196F3;
      box-shadow: 0 0 0 3px rgba(33,150,243,0.1);
    }
    textarea.form-control { resize: vertical; min-height: 100px; }
    .form-row { display: flex; gap: 16px; }
    .form-row .form-group { flex: 1; }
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
    .btn-primary { background: #2196F3; color: white; }
    .btn-primary:hover { background: #1976D2; }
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
    <h2>新規提案登録</h2>

    <%-- action属性（アクション属性）でPOST送信先のURLを指定 --%>
    <form action="${pageContext.request.contextPath}/proposals/new" method="post">

      <div class="form-row">
        <div class="form-group">
          <label>提案番号 <span class="required">*</span></label>
          <input type="text" name="proposalNumber" class="form-control"
                 placeholder="例：KZ-2025-001" required>
        </div>
        <div class="form-group">
          <label>提案日 <span class="required">*</span></label>
          <input type="date" name="proposalDate" class="form-control" required>
        </div>
      </div>

      <div class="form-group">
        <label>タイトル <span class="required">*</span></label>
        <input type="text" name="title" class="form-control"
               placeholder="例：部品取付工程の作業手順見直し" required>
      </div>

      <div class="form-group">
        <label>問題点・現状</label>
        <textarea name="currentProblem" class="form-control"
                  placeholder="現状の問題点や課題を具体的に記載してください"></textarea>
      </div>

      <div class="form-group">
        <label>改善案・対策</label>
        <textarea name="improvementPlan" class="form-control"
                  placeholder="具体的な改善案や対策を記載してください"></textarea>
      </div>

      <div class="form-group">
        <label>期待される効果</label>
        <textarea name="expectedEffect" class="form-control"
                  placeholder="改善により期待される効果を記載してください"></textarea>
      </div>

      <div class="form-row">
        <div class="form-group">
          <label>提案者名</label>
          <input type="text" name="proposerName" class="form-control"
                 placeholder="例：山田 太郎">
        </div>
        <div class="form-group">
          <label>部署名</label>
          <input type="text" name="department" class="form-control"
                 placeholder="例：製造1課">
        </div>
        <div class="form-group">
          <label>ステータス</label>
          <select name="status" class="form-control">
            <option value="未対応">未対応</option>
            <option value="検討中">検討中</option>
            <option value="採用">採用</option>
            <option value="却下">却下</option>
          </select>
        </div>
      </div>

      <div class="form-actions">
        <%-- 一覧画面に戻るボタン --%>
        <a href="${pageContext.request.contextPath}/proposals" class="btn btn-secondary">キャンセル</a>
        <button type="submit" class="btn btn-primary">登録する</button>
      </div>

    </form>
  </div>
</div>

</body>
</html>
