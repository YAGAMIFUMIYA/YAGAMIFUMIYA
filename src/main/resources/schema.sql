--テーブルが存在したら削除する
DROP TABLE IF EXISTS todos;
DROP TABLE IF EXISTS authentications;
DROP TYPE IF EXISTS role;
--テーブルを作成する
CREATE TABLE todos
(
    --Todo(id）：主キー
    id         SERIAL PRIMARY KEY,
    --Todo(すること）：NULL不許可
    todo       VARCHAR(255) NOT NULL,
    --detail(説明）
    detail     TEXT,
    --created_at(作成日時）
    created_at timestamp without time zone,
    --updated_at(更新日時）
    update_at  timestamp without time zone
);
--
-- --     認証情報を格納するテーブル
--     CREATE TABLE authentications (
--     --ユーザー名：主キー
--         username VARCHAR(50) PRIMARY KEY,
--     --パスワード
--         password VARCHAR(255) NOT NULL
-- );
-- 権限用のENUM型
CREATE TYPE role AS ENUM ('ADMIN','USER');
-- 認証情報を格納するテーブル
CREATE TABLE authentications(
--     ユーザー名：主キー
    username VARCHAR(50) PRIMARY KEY,
--     パスワード
    password VARCHAR(255) NOT NULL,
--  権限
    authority role NOT NULL,
--     表示名
    displayname VARCHAR(100) NOT NULL
);

