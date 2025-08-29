# Todoアプリ（勉強用）

## はじめに

- このアプリケーションはSpringBootの個人勉強用に実装したもので、あくまでもサンプルです。
- ビルドのことは考えていません。
- Junit未実装です（ライブラリは入れているので実装はできます）。

## 実装環境等

- Pleiades All In One Eclipse 2025
- java21（OpenJdk 21.0.7 ※Pleiadesに含んでいるもの）
- spring boot（3.5.4）
- spring web,spring jpa, spring asp
- [bootstrap5](https://getbootstrap.jp/docs/5.3/getting-started/introduction/)
- [bootstrap-datatables](https://datatables.net/manual/styling/bootstrap5)
- [bootstrap-datepicker](https://bootstrap-datepicker.readthedocs.io/en/latest/)
- h2db

## 簡単な仕様説明

- ログイン機能無し
 - localhost:8080へアクセスすると一覧表示がでます。
- 一覧表示
 - 追加、編集、削除、完了のボタンがあります。
 - ページング機能があります。
- 編集（登録済の「やること」を修正します）
- 新規登録（新しい「やること」を作成します）
- 削除（ステータスを更新して一覧に戻ります。削除したものは一覧に表示されません）
- 完了（ステータスを更新して一覧に戻ります。完了したものは一覧に表示されません）

## その他

- h2dbのWEBコンソール
 - 起動してlocalhost:8080/h2-consoleにアクセスする。アクセス後は接続情報を参考。
- DB作成用と初期データ作成用に、DBフォルダにSQLを格納しています。
- ログファイルの出力先はlogback.xmlを参照
