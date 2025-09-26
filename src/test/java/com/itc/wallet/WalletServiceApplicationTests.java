package com.itc.wallet;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class WalletServiceApplicationTests extends Containers {

    @Autowired
    MockMvc mvc;

    @Test
    @Sql(statements = """
            insert into wallets(id, balance, currency)
            values ('3fa85f64-5717-4562-b3fc-2c963f66afa6', 1000.00, 'RUB')
            on conflict (id) do nothing;
            """)
    void deposit200_and_getBalance200() throws Exception {
        var body = """
                {
                  "walletId": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
                  "operationType": "DEPOSIT",
                  "amount": 6
                }
                """;

        mvc.perform(post("/api/v1/wallet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.walletId").value("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
                .andExpect(jsonPath("$.currency").value("RUB"));

        mvc.perform(get("/api/v1/wallets/{id}", "3fa85f64-5717-4562-b3fc-2c963f66afa6"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.walletId").value("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
                .andExpect(jsonPath("$.currency").value("RUB"));
    }
}
