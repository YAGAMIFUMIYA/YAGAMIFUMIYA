--一件目のデータ登録
INSERT INTO todos(todo, detail, created_at, update_at) VALUES
    ('買い物', 'スーパーで食材を購入する', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
--二件目のデータ登録
INSERT INTO todos(todo, detail, created_at, update_at) VALUES
    ('図書館に行く', '本を借りる', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
--三件目のデータ登録
INSERT INTO todos(todo, detail, created_at, update_at) VALUES
    ('ジムに行く', '運動する', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 認証テーブルへのダミーデータの追加
INSERT INTO authentications(username, password, authority,displayname) VALUES ('admin', '$2a$10$80By2xVD9U9W8AFGrqqJrOvP.JvvKx8.zqXKuNSplTBWteHZwrk.q','ADMIN','菅理太郎');
INSERT INTO authentications(username, password, authority,displayname) VALUES ('user','$2a$10$D8UszH.oCNYi3LfcQVrVEuIZtuoGe6ddsizRl6Lap7cB5999xfCnK','USER','一般花子');