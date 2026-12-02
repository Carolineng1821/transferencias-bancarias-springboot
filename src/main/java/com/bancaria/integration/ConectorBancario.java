
package com.bancaria.integration;

import com.bancaria.integration.dto.ValidacionBancariaRequest;
import com.bancaria.integration.dto.ValidacionBancariaResponse;

public interface ConectorBancario {

    ValidacionBancariaResponse validar(
            ValidacionBancariaRequest request);
}
