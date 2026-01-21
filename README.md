# javaee-db-demo

Jakarta EE(Java EE) demo for DB(JPA/JDBC) read  
Jakarta EE (Java EE) を使用した DB 読み取りのデモ。

## 1. Setup and Execute / 準備と実行

## 1.1 Purpose / プロジェクトの目的
- Jakarta EE 10 の基本機能（CDI, JPA, Jakarta REST）の動作確認
- Payara Micro 環境での H2 Database (In-Memory) 操作の習得
- Docker 環境などへの展開を見据えた軽量な Jakarta EE 開発の体験

## 1.2. Requirements （動作環境/技術スタック）
- **Java**: 17
- **Framework**: Jakarta EE 10
- **Runtime**: Payara Micro 6.2025.1
- **Database**: H2 Database (In-Memory)
- **Build**: Maven (Maven Wrapper)

## 1.3. Usage （起動方法）
プロジェクトのルートディレクトリで以下のコマンドを実行します。  
(※ Linux/macOS では `chmod +x mvnw` が必要な場合があります)

```bash
./mvnw clean package payara-micro:start
```

## 1.4. Access / URL （接続確認/確認URL）
サーバー起動後、以下のURLにアクセスして動作を確認します。

| 内容 | URL | 確認ポイント |
| :--- | :--- | :--- |
| **トップ画面** | [http://localhost:8080](http://localhost:8080) | `index.html` の内容が表示されること |
| **Hello API** | [http://localhost:8080/rest/hello](http://localhost:8080/rest/hello) | "Hello from Jakarta EE" 等の文字列が返ること |
| **H2 Console** | (設定後有効化) | DBの内部状態を確認（実装フェーズで追加予定） |

## 2. Repository Operation Rules / 本リポジトリの運用ルール

### 2.1. Purpose / 目的
- リポジトリ破壊を避ける  
- 初期状態を保持し、ロールバックを可能にする  
- `dev` への直接マージを禁止し、安全な運用を行う  

### 2.2. Branch Strategy / ブランチ戦略
| Branch | Description |
| :--- | :--- |
| **main** | リポジトリ保護のため空のまま運用 |
| **initial** | プロジェクト初期構成を保持するブランチ |
| **dev** | 開発の起点となるブランチ |
| **feature/** | イシュー単位で作成する作業ブランチ |
| **integration/** | feature マージ検証用の一時ブランチ |


---

### 2.3. Repository Creation Flow / リポジトリ作成時

#### **main**
- 何も書かずに初回コミット  
```bash
git commit --allow-empty -m "Initial blank commit"
```

#### **initial**
- `main` から作成し、プロジェクトの初期構成をコミット  
```bash
git checkout main
git checkout -b initial
# .gitignore へ .env / bin/ / out/ を追記後に実行
git add .
git commit -m "Add initial project structure"
```

#### **dev**
- `initial` から作成。開発の基点。
```bash
git checkout initial
git checkout -b dev
```
---

### 2.4. Repository Operation Flow / リポジトリ運用時

#### **feature/(issue-name)** - `dev` から作成し、作業を行う
```bash
git checkout dev
git fetch origin
git pull origin dev
git checkout -b feature/(issue-name)
```

#### **integration/(issue-name)** - マージ検証用の一時ブランチ。テスト後、問題なければ PR を作成して `dev` へ。
```bash
# 検証ブランチの作成とマージ
git checkout dev
git checkout -b integration/(issue-name)
git merge feature/(issue-name)

# 問題がある場合は削除してやり直し
git checkout dev
git branch -D integration/(issue-name)
