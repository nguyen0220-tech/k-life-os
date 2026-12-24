ALTER TABLE account_verification
DROP
CONSTRAINT fkeb0tx723kd2buvhnnxge654hl;

ALTER TABLE account_verification
    ADD CONSTRAINT fk_account_ver_user
        FOREIGN KEY (user_id)
            REFERENCES users (id)
            ON DELETE CASCADE;