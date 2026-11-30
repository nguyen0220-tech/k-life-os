-- cho phép null để hỗ trợ khi đăng nhập với google
ALTER TABLE user_avatar
    ALTER COLUMN public_id DROP NOT NULL;

ALTER TABLE users
    ALTER COLUMN visa DROP NOT NULL,
    ALTER COLUMN visa_expire DROP NOT NULL,
    ALTER COLUMN topik_level DROP NOT NULL,
    ALTER COLUMN topik_expire DROP NOT NULL,
    ALTER COLUMN gpa DROP NOT NULL,
    ALTER COLUMN certified_university DROP NOT NULL;