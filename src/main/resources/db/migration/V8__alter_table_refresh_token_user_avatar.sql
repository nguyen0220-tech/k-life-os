ALTER TABLE refresh_token
    DROP CONSTRAINT fkjtx87i0jvq2svedphegvdwcuy;

ALTER TABLE refresh_token
    ADD CONSTRAINT fk_refresh_token_user
        FOREIGN KEY (user_id)
            REFERENCES users (id);

ALTER TABLE user_avatar
    DROP CONSTRAINT fklatwcvwggmxieyymk3e3aah09;

ALTER TABLE user_avatar
    ADD CONSTRAINT fk_user_avatar_user
        FOREIGN KEY (user_id)
            REFERENCES users (id)
            ON DELETE CASCADE;

ALTER TABLE working_contract
    DROP CONSTRAINT fkgunqaq37mf53ms3koyen6lm5j;

ALTER TABLE working_contract
    ADD CONSTRAINT fk_working_contract_user
        FOREIGN KEY (user_id)
            REFERENCES users (id)
            ON DELETE CASCADE;