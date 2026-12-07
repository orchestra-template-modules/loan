package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class LoanResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(LoanResources)

    @Path("/loan")
    static void loan() {
        logger.info("Loan service called")
    }
}
