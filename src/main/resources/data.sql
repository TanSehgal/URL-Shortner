MERGE INTO url_mapping (short_code, original_url, created_at, click_count)
KEY(short_code)
VALUES ('google', 'https://www.google.com', CURRENT_TIMESTAMP(), 0);
