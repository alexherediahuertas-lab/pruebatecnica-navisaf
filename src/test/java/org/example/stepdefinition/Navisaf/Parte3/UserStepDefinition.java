package pe.interbank.ccd.stepdefinition.user;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import net.serenitybdd.core.Serenity;

import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import pe.interbank.ccd.endpoint.BaseUrl;
import pe.interbank.ccd.endpoint.Users;
import pe.interbank.ccd.model.Loan;
import pe.interbank.ccd.task.autenticacion.AuthenticationRoleTokenPstVdos;
import pe.interbank.ccd.task.autenticacion.RoleSelection;
import pe.interbank.ccd.task.loans.*;

import pe.interbank.ccd.task.pedidosAdicionales.ApiRestructuringPaSeguro;
import pe.interbank.ccd.task.pedidosAdicionales.ApiRestructuringPaValoresSeguro;
import pe.interbank.ccd.task.pedidosAdicionales.validacion.*;

import pe.interbank.ccd.task.pedidosAdicionales.ApiRestructuringPa;
import pe.interbank.ccd.task.pedidosAdicionales.ApiRestructuringPaValores;
import pe.interbank.ccd.task.pedidosAdicionales.entrega3.LoanPaymentFeeWithoutAmount;
import pe.interbank.ccd.task.productDirectory.ApiLoansGeneralInformation;

import pe.interbank.ccd.util.ArchivoInfo;
import pe.interbank.ccd.util.Utils;

import java.time.LocalDate;

import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.rest.questions.ResponseConsequence.seeThatResponse;
import static org.hamcrest.Matchers.equalTo;

public class LoanStepDefinition {

    @Steps
    BaseUrl base;

    @Given("que se desea realizar el registro del pago de un prestamo")
    public void queSeDeseaRealizarElRegistroDelPagoDeUnPrestamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se adiciona la informacion del prestamo (.*), (.*), (.*), (.*), (.*), (.*), (.*), (.*) del servicio POST (LoanPayment)")
    public void seAdicionaLaInformacionDelPrestamoNumero_prestamoMontoCodigoCuenta(String prepago, String monto, String formaPago, String moneda, String cuenta, String tipoColeccion, String tipoReduccion, String tipoAplicacion, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoan()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanPayment.loadData(prepago, monto, formaPago, moneda, cuenta, tipoColeccion, tipoReduccion, tipoAplicacion)
        );

    }

    @Given("que se desea realizar la consulta de los detalles de un abono de un préstamo")
    public void queSeDeseaRealizarLaConsultaDeLosDetallesDeUnAbonoDeUnPrestamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }


    @When("^se envia la informacion de numero de prestamo al servicio GET (LoanGetPaymentDetail)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioGETDelPrestamo(String servicio) {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoan()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanGetPaymentDetail.loadData()
        );
    }

    @Given("que se desea realizar la consulta del próximo pago de un préstamo")
    public void queSeDeseaRealizarLaConsultaDelPróximoPagoDeUnPréstamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia informacion de numero de prestamo al servicio GET del (prestamo)")
    public void seEnviaInformacionDeNumero_prestamoAlServicioGETDelPrestamo(String tipo) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoan()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanGetNextPayment.loadData()
        );
    }

    @Given("que se desea realizar la consulta del prestamo que esta asignado a un cliente")
    public void queSeDeseaRealizarLaConsultaDelPrestamoQueEstaAsignadoAUnCliente() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion (.*) al servicio GET (LoansGetAll_V2)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioGETLoansPostByIdentifier_V(String codigoUnico, String servicio) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansGetArrangement.loadData(codigoUnico)
        );
    }

    @Given("que se desea realizar la creacion de un prestamo")
    public void queSeDeseaRealizarLaCreacionDeUnPrestamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion (.*) al servicio POST (LoansPost_V2)")
    public void seEnviaLaInformacionCodigo_unicoAlServicioGETLoansPost_V(String codigoUnico, String servicio) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangement.loadData(codigoUnico)
        );
    }

    @When("se envia la informacion del codigo de cliente {string} al servicio POST LoansPostV2 con los datos para el prestamo de {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void seEnviaLaInformacionDelCodigoDeClienteAlServicioPOSTLoansPostV2ConLosDatosParaElPrestamoDe(String customer, String loanPeriod, String periodNumber, String approvedAmount, String updatedDisbursementAmount, String operationTypeCode, String loanDestination, String loanSector, String officer, String isFixedPaymentDate, String fixedPaymentDay, String fundsSources, String currency, String avoidHolidays, String deliveryDate, String collectionType, String isRenewable, String restructured, String acceptPrepayment, String isInterestRateAdjustable, String reductionType, String annualEffectiveRate, String reimbursementType) {

        Loan prestamo = new Loan(customer, loanPeriod, periodNumber, approvedAmount, updatedDisbursementAmount, operationTypeCode, loanDestination, loanSector, officer, isFixedPaymentDate, fixedPaymentDay, fundsSources, currency, avoidHolidays, deliveryDate, collectionType, isRenewable, restructured, acceptPrepayment, isInterestRateAdjustable, reductionType, annualEffectiveRate, reimbursementType);

        theActorInTheSpotlight().attemptsTo(
                ApiLoansPost.loadData(prestamo)
        );
    }


    @Given("que se desea realizar la consulta de los detalles generales de un préstamo")
    public void queSeDeseaRealizarLaConsultaDeLosDetallesGeneralesDeUnPréstamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion del numero de prestamo al servicio POST (LoansPostBy-identifier_V2)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioPOSTDelPrestamo(String servicio) {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanByIdentifier.loadData()
        );
    }

    @Given("que se desea realizar la modificacion de un préstamo")
    public void queSeDeseaRealizarLaModificacionDeUnPréstamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion (.*), (.*) al servicio PATCH (LoansPathcBy-identifier_V2)")
    public void seEnviaLaInformacionNumero_prestamoTeaNumero_periodoAlServicioPATCHDelPrestamo(String tea, String periodo, String servicio) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoanByIdentifierPatch.loadData(tea, periodo)
        );
    }


    @Given("que se desea realizar la reversión una transacción del préstamo.")
    public void queSeDeseaRealizarLaReversionUnaTransacciónDelPréstamo() {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion (.*) al servicio POST (ReverseTransactions)")
    public void seEnviaLaInformacionNumero_prestamoTeaNumero_periodoAlServicioPOSTReverseTransactions(String codigoTransaccion, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanTransactionalV2()));
        theActorInTheSpotlight().attemptsTo(
                ApiReverseTransactions.loadData(codigoTransaccion)
        );
    }

    @Given("que se desea realizar la reestructuración de préstamos.")
    public void queSeDeseaRealizaLaReestructuracionDePrestamos() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
//        ArchivoInfo.textoArchivoTransaccion();
//        ArchivoInfo.actualizarArchivoTransaccion("COD|00008258|");
//        ArchivoInfo.busquedaFilaArchivo("COD|00008258|");
//        ArchivoInfo.textoArchivoTransaccion();

    }

    @When("^se envia la informacion del numero de prestamo, (.*), (.*) al servicio POST (Restructuring)")
    public void seEnviaLaInformacionNumero_prestamoNemonicValueAlServicioPOSTRestructuring(String nemonic, String value, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisRestructuring()));
        theActorInTheSpotlight().attemptsTo(
                ApiRestructuring.loadData(nemonic, value)
        );
    }

    @Given("que se desea realizar la simulacion de una reestructuracion de prestamos.")
    public void queSeDeseaRealizarLaSimulacionDeUnaReestructuracionDePrestamos() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia informacion (.*), (.*), (.*), (.*), (.*), (.*), (.*) al servicio POST (SimulationRestructuring)")
    public void seEnviaLaInformacionNumero_prestamoNemonicValueAlServicioPOSTSimulationRestructuring(String capType, String restParame, String genParam, String payParam, String amortParam, String addlData, String headings, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisRestructuring()));
        theActorInTheSpotlight().attemptsTo(
                ApiRestructuringPaValoresSeguro.loadData(capType, restParame, genParam, payParam, amortParam, addlData, headings)
        );
        theActorInTheSpotlight().attemptsTo(
                ApiSimulationRestructuring.loadData()
        );
    }

    @Given("que se desea realizar la consulta del estado de una transacción asincrona")
    public void queSeDeseaRealizarLaConsultaDelEstadoDeUnaTransaccionAsincrona() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion del codigo de transaccion asincrona al servicio GET (InfrastructureBusiness)")
    public void seEnviaLaInformacionNumero_prestamoNemonicValueAlServicioGETInfrastructureBusiness(String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisInfraBusiness()));
        theActorInTheSpotlight().attemptsTo(
                ApiInfrastructureBusiness.loadData()
        );
    }

    @Given("que se desea realizar la consulta de los Datos adicionales de un Prestamo")
    public void queSeDeseaRealizarLaConsultaDeLosDatosAdicionalesDeUnPrestamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion del numero de prestamo al servicio POST (LoanAdditionalIdentifier)")
    public void seEnviaLaInformacionNumeroPrestamoAlServicioGETLoanNumberLoanItems(String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlAdditionalDataV2()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanNumberLoanItems.loadData()
        );
    }

    @Given("que se desea realizar una simulacion de un prestamo")
    public void queSeDeseaRealizarUnaSimulacionDeUnPrestamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanSimulation()));
    }

    @When("^se envia la informacion (.*), (.*), (.*), (.*) al servicio POST (LoanSimulation)")
    public void seEnviaLaInformacionNombrePeriodoMonto_lineaAlServicioPOSTLoanNumberLoanItems(String nombre, String tipoOperacion, String periodo, String montoLinea, String servici) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoanSimulation.loadData(nombre, tipoOperacion, periodo, montoLinea)
        );
    }

    @Given("que se desea realizar una Consulta los posibles cambios de estado del prestamo.")
    public void queSeDeseaRealizarUnaConsultaLosPosiblesCambiosDeEstadoDelPrestamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion del numero de prestamo al servicio POST (Possibles States)")
    public void seEnviaLaInformacionNombrePeriodoMonto_lineaAlServicioPOSTPossiblesStates(String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanChangeSituation()));
        theActorInTheSpotlight().attemptsTo(
                ApiPossiblesStates.loadData()
        );
    }

    @Given("que se desea Cambiar el estado del prestamo a un estado permitido.")
    public void queSeDeseaCambiarElEstadoDelPrestamoAUnEstadoPermitido() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion (.*) al servicio PATCH (Situation-ChangesBy-Identifier)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioPATCHSituationChangesByIdentifier(String code, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanChangeSituation()));
        theActorInTheSpotlight().attemptsTo(
                ApiSituationChangesByIdentifier.loadData(code)
        );
    }

    @Given("que se desea cambiar el estado del prestamo a judicial")
    public void queSeDeseaCambiarElEstadoDelPrestamoAJudicial() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion del numero de prestamo al servicio PATCH (Situation-Changes-LegalBy-Identifier)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioPATCHSituationChangesLegalByIdentifier(String servicio) {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanChangeSituation()));
        theActorInTheSpotlight().attemptsTo(
                ApiSituationChangesLegalByIdentifier.loadData()
        );
    }

    @Given("que se desea cambiar el estado del prestamo a castigado")
    public void queSeDeseaCambiarElEstadoDelPrestamoACastigado() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion del numero de prestamo al servicio PATCH (Situation-Changes-PunishmentBy-Identifier)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioPATCHSituationChangesPunishmentByIdentifier(String servicio) {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanChangeSituation()));
        theActorInTheSpotlight().attemptsTo(
                ApiSituationChangesPunishmentByIdentifier.loadData()
        );
    }

    @Given("que se desea cambiar el estado del préstamo a anulado.")
    public void queSeDeseaCambiarElEstadoDelPréstamoAAnulado() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));


    }

    @When("^se envia la informacion del numero de prestamo al servicio PATCH (Situation-Changes-RejectedBy-Identifier)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioPATCHSituationChangesRejectedByIdentifier(String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanChangeSituation()));
        theActorInTheSpotlight().attemptsTo(
                ApiSituationChangesRejectedByIdentifier.loadData()
        );
    }

    @Given("que se desea consultar saldos del prestamo")
    public void queSeDeseaConsultarSaldosDelPrestamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion de numero de prestamo al servicio POST (BalancesPostBy-identifier)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioPOSTBalancesPostByIdentifier(String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanBalances()));
        theActorInTheSpotlight().attemptsTo(
                ApiBalancesPostByIdentifier.loadData()
        );
    }

    @Given("que se desea consultar la tabla de amortización del préstamo")
    public void queSeDeseaConsultarLaTablaDeAmortizaciónDelPréstamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion del numero de prestamo al servicio POST (LoansAmortizations)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioPOSTLoansAmortizations(String servicio) {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanAmortizations()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansAmortizations.loadData()
        );
    }

    @Given("que se desea realizar la creacion del desembolso y liquidación de un prestamo individual.")
    public void queSeDeseaRealizarLaCreacionDelDesembolsoYLiquidacionDeUnPrestamoIndividual() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));

    }

    @And("^se genera un numero de prestamo con (.*)")
    public void seGeneraUnNumeroDePrestamoConCodigo_unico(String codigoUnico) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangement.loadData(codigoUnico)
        );
    }

    @And("^se genera un prestamo con (.*), (.*), (.*), (.*), (.*), (.*), (.*)")
    public void seGeneraUnNumeroDePrestamoConCodigo(String codigoUnico, String monto_aprobado, String monto_desembolsar, String periodo, String numero_periodo, String tipo_operacion, String tea) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangementV4.loadData(codigoUnico, monto_aprobado, monto_desembolsar, periodo, numero_periodo, tipo_operacion, tea)
        );
    }


    @And("se genera el numero de prestamo con {string} y los datos {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void seGeneraUnNumeroDePrestamoConCodigo_unic(String codigo_unico, String p_period, String p_periodNumber, String p_approvedAmount, String p_disbursementAmount, String p_operationType, String p_destination, String p_sector, String p_officer, String p_PaymentDate, String p_PaymentDay, String p_fundsSources, String p_currency, String avoidHolidays, String deliveryDate, String collectionType, String isRenewable, String restructured, String acceptPrepayment, String isInterestRateAdjustable, String reductionType, String annualEffectiveRate, String reimbursementType) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangementV3.loadData(codigo_unico, p_period, p_periodNumber, p_approvedAmount, p_disbursementAmount, p_operationType, p_destination, p_sector, p_officer, p_PaymentDate, p_PaymentDay, p_fundsSources, p_currency, avoidHolidays, deliveryDate, collectionType, isRenewable, restructured, acceptPrepayment, isInterestRateAdjustable, reductionType, annualEffectiveRate, reimbursementType)
        );
    }

    @And("^se genera un numero de prestamo de (.*), (.*), (.*) con (.*)")
    public void seGeneraUnNumeroDePrestamoDeMonto_prestamoConCodigo_unico(String montoPrestamo, String cuota, String tea, String codigoUnico) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangementV2.loadData(montoPrestamo, cuota, tea, codigoUnico)
        );
    }

    @And("^se generan (.*) numero de prestamo de (.*), (.*), (.*) con (.*)")
    public void seGeneraPrestamosNumeroDePrestamoDeTea_inicialConCodigo_unico(String cantidadPrestamos, String montoPrestamo, String cuota, String tea, String codigoUnico) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangementV2.loadData(montoPrestamo, cuota, tea, codigoUnico)
        );
        String numeroprestamo = theActorInTheSpotlight().recall("loanNumber");
        System.out.println("numeroPrestamo1:" + numeroprestamo);
        theActorInTheSpotlight().remember("cantidadPrestamos", cantidadPrestamos);
        theActorInTheSpotlight().remember("loanNumber1", numeroprestamo);
        theActorInTheSpotlight().remember("montoPrestamoAdicional1", montoPrestamo);
    }

    @And("^se genera un numero de prestamo de (.*), (.*), (.*), (.*) y (.*)")
    public void seGeneraUnNumeroDePrestamoDeMonto_prestamoConCodigounicoSeguro(String montoPrestamo, String cuota, String tea, String codigoUnico, String seguro) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangementV2Seguro.loadData(montoPrestamo, cuota, tea, codigoUnico, seguro)
        );
    }

    @And("^se genera el numero de prestamo de (.*), (.*), (.*), (.*), (.*), (.*) con (.*)")
    public void seGeneraUnNumeroDePrestamoDeMonto_prestamoConCodigounicoDatosAdicionales(String montoAprobado, String montoDesembolso, String cuota, String tea, String codigoUnico, String seguro, String datosAdicionales) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangementV2DatosAdicionales.loadData(montoAprobado, montoDesembolso, cuota, tea, codigoUnico, seguro, datosAdicionales)
        );
    }


    @When("^se envia la informacion (.*), (.*), (.*) al servicio POST (Disbursements)")
    public void seEnviaLaInformacionNumero_prestamoForma_pagoAlServicioPOSTDisbursements(String formaPago, String moneda, String numeroCta, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisDisbursements()));
        theActorInTheSpotlight().attemptsTo(
                ApiDisbursements.loadData(formaPago, moneda, numeroCta)
        );
    }

    @Given("que se desea realizar la eliminacion de un desembolso")
    public void queSeDeseaRealizarLaEliminacionDeUnDesembolso() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));

    }

    @When("^se envia la informacion al servicio DELETE (DisbursementsDelete)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioDELETEDisbursements(String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisDisbursements()));
        theActorInTheSpotlight().attemptsTo(
                ApiDisbursementsDelete.loadData()
        );
    }

    @Given("que se desea realizar la creación de desembolso de un prestamo individual.")
    public void queSeDeseaRealizarLaCreacionDeDesembolsoDeUnPrestamoIndividual() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion (.*), (.*), (.*), (.*), (.*), (.*), (.*), (.*), (.*) al servicio POST (RecordDisbursements)")
    public void seEnviaLaInformacionNumero_prestamoNumero_cuentaAlServicioPOSTRecordDisbursements(String formaPago, String monto, String moneda, String numeroCuenta, String termino, String sucursalDestino, String tipoBeneficiario, String codigoCliente, String nombreCliente, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisDisbursements()));
        theActorInTheSpotlight().attemptsTo(
                ApiRecordDisbursements.loadData(formaPago, monto, moneda, numeroCuenta, termino, sucursalDestino, tipoBeneficiario, codigoCliente, nombreCliente)
        );
    }

    @Given("que se desea realizar la liquidacion del desembolso de un prestamo individual.")
    public void queSeDeseaRealizarLaLiquidacionDelDesembolsoDeUnPrestamoIndividual() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion de (.*), (.*) al servicio POST (LiquidateDisbursements)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioPOSTLiquidateDisbursements(String moneda, String numeroCuenta, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisDisbursements()));
        theActorInTheSpotlight().attemptsTo(
                ApiLiquidateDisbursements.loadData(moneda, numeroCuenta)
        );
    }

    @And("^se realiza el desembolso del prestamo con (.*), (.*), (.*)")
    public void seRealizaElDesembolsoDelPrestamo(String monto, String numeroCuenta, String paymentForm) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisDisbursements()));
        theActorInTheSpotlight().attemptsTo(
                ApiRecordDisbursements.loadData(paymentForm, monto, "0", numeroCuenta, "12", "1", "P", "1", "JOSE RIVERA RAMOS")
        );
    }

    @And("^se tiene el numero de prestamo (.*)")
    public void seTieneElNumeroDePrestamoNumero_prestamo(String numeroPrestamo) {
        theActorInTheSpotlight().remember("loanNumber", numeroPrestamo);
//        theActorInTheSpotlight().remember("tea", "24.0");
//        theActorInTheSpotlight().remember("numeroCuotas", "10");
    }

    @And("^se indica el numero de prestamo (.*), con (.*), (.*), (.*), (.*), (.*)")
    public void seIndicaElNumeroDePrestamoLoanNumberConCuotasCanceladas(String numeroPrestamo, String montoInicial, String perisodoInicial, String teaInicial, int cuotasCanceladas, String cuotaEstado) {
        theActorInTheSpotlight().remember("loanNumber", numeroPrestamo);
        theActorInTheSpotlight().remember("montoPrestamo", montoInicial);
        theActorInTheSpotlight().remember("periodNumber", perisodoInicial);
        theActorInTheSpotlight().remember("annualEffectiveRate", teaInicial);
        theActorInTheSpotlight().remember("tea", teaInicial);
        theActorInTheSpotlight().remember("nroCuotasPagadas", cuotasCanceladas);
        theActorInTheSpotlight().remember("estadoCuotaFinal", cuotaEstado);

    }

    @And("se realiza el desembolso del prestamo y liquidacion")
    public void seRealizaElDesembolsoDelPrestamoYLiquidacion() {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisDisbursements()));
        theActorInTheSpotlight().attemptsTo(
                ApiDisbursements.loadData("040", "0", "123456")
        );

    }

    @And("^se realiza el registro del pago de un prestamo con (.*), (.*), (.*), (.*)")
    public void seRealizaElRegistroDelPagoDeUnPrestamo(String monto, String formaPago, String moneda, String cuenta) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoan()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanPayment.loadData("true", monto, formaPago, moneda, cuenta, "P", "N", "D")
        );
    }

    @Given("que se desea consultar la información general de productos del sistema bancario.")
    public void queSeDeseaConsultarLaInformaciónGeneralDeUnProductosDeProductosDelSistemaBancario() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getAuthOfficialsV2()));
    }

    @When("^se envia la informacion (.*) al servicio GET (BankingProducts)")
    public void seEnviaLaInformacionModuloAlServicioGETBankingProducts(String modulo, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisProductManager()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansBankingProducts.loadData(modulo)
        );
    }

    @Given("que se desea consultar la información general de tipos de monedas del sistema bancario.")
    public void queSeDeseaConsultarLaInformaciónGeneralDeTiposDeMonedasDelSistemaBancario() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getAuthOfficialsV2()));
        theActorInTheSpotlight().attemptsTo(
                AuthenticationRoleTokenPstVdos.loadData(Users.API_USER_TOKEN.getEndpoint(), Users.API_PASS_TOKEN.getEndpoint())
        );
    }

    @When("^se envia la informacion (.*) al servicio GET (Currencies)")
    public void seEnviaLaInformacionProductIdAlServicioGETCurrencies(String productId, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisProductManager()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansCurrencies.loadData(productId)
        );
    }


    @Given("que se desea consultar la información general de procesos gestionados  del sistema bancario.")
    public void queSeDeseaConsultarLaInformaciónGeneralDeProcesosGestionadosDelSistemaBancario() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getAuthOfficialsV2()));
        theActorInTheSpotlight().attemptsTo(
                AuthenticationRoleTokenPstVdos.loadData(Users.API_USER_TOKEN.getEndpoint(), Users.API_PASS_TOKEN.getEndpoint())
        );
    }

    @When("^se envia la informacion (.*) al servicio GET (ManagedProcesses)")
    public void seEnviaLaInformacionProductIdAlServicioGETManagedProcesses(String productId, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisProductManager()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansManagedProcesses.loadData(productId)
        );
    }

    @Given("que se desea validar credenciales para generacion de token official version dos")
    public void queSeDeseaValidarCredencialesParaGeneracionDeTokenOfficialV() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getAuthOfficialsV2()));

    }

    @When("^se envia la informacion de usuario y password al servicio POST (AuthenticationRolePST) version dos")
    public void seEnviaLaInformacionDeUsuarioYPasswordAlServicioGETAuthenticationRolePSTV(String servicio) {
        theActorInTheSpotlight().attemptsTo(
                AuthenticationRoleTokenPstVdos.loadData(Users.API_USER_TOKEN.getEndpoint(), Users.API_PASS_TOKEN.getEndpoint())
        );
    }

    @Given("que se desea validar seleccion de rol para un usuario")
    public void queSeDeseaValidarSeleccionDeRolParaUnUsuario() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getAuthOfficialsV2()));
        theActorInTheSpotlight().attemptsTo(
                AuthenticationRoleTokenPstVdos.loadData(Users.API_USER_TOKEN.getEndpoint(), Users.API_PASS_TOKEN.getEndpoint())
        );
    }

    @When("^se envia la informacion de (.*) al servicio POST (RoleSelection)")
    public void seEnviaLaInformacionDeRoleCodeAlServicioPOSTRoleSelection(String roleCode, String servicio) {
        theActorInTheSpotlight().attemptsTo(
                RoleSelection.loadData(Users.API_USER_TOKEN.getEndpoint(), roleCode)
        );
    }

    @And("^se realiza la creación de desembolso de un préstamo individual con (.*), (.*)")
    public void seRealizaLaCreaciónDeDesembolsoDeUnPréstamoIndividualConMontoNumero_cuenta(String monto, String numeroCuenta) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisDisbursements()));
        theActorInTheSpotlight().attemptsTo(
                ApiRecordDisbursementsV2.loadData(monto, numeroCuenta)
        );
    }

    @And("^se realiza una restructuracion del prestamo (.*), (.*)")
    public void seRealizaUnaRestructuracionDelPrestamoNemonicValue(String nemonic, String value) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisRestructuring()));
        theActorInTheSpotlight().attemptsTo(
                ApiRestructuring.loadData(nemonic, value)
        );
    }

    @Given("que se desea realizar la amortizacion de un prestamo")
    public void queSeDeseaRealizarLaAmortizacionDeUnPrestamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @When("^se envia la informacion del numero de prestmamo al servicio POST (LoansAmortizations)")
    public void seEnviaLaInformacionDelNumeroDePrestmamoAlServicioPOSTLoansAmortizations(String servicios) {
    }


    @When("^se envia la informacion (.*) al servicio PATCH (LoansAdditionalDataV2)")
    public void seEnviaLaInformacionNumero_prestamoAlServicioPATCHLoansAdditionalData(String loansAdditionalData, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlAdditionalDataV2()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansAdditionalDataV2Patch.loadData(loansAdditionalData)
        );
    }


    @Given("que se desea realizar la creacion de un credito.")
    public void queSeDeseaRealizarLaCreacionDeUnCredito() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }


    @And("^se valida los seguros no endosados en cronograma (.*), (.*)")
    public void seValidaLosSegurosNoEndosadosEnCronogramaSeguro_inicial(String seguros, String datosAdicionales) {
        ///OBTENER INFORMACION DE SERVICIO DE AMORTIZACION
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanAmortizations()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansAmortizations.loadData()
        );

        ///VALIDAR INFORMACION
        theActorInTheSpotlight().attemptsTo(
                ValidateAmortizationsInsurance.loadData(seguros, datosAdicionales)
        );
    }

    @And("^se valida los valores de datos adicionales (.*)")
    public void seValidaLosValoresDeDatosAdicionales(String datosAdicionales) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlAdditionalDataV2()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanNumberLoanItems.loadData()
        );
        ///VALIDAR INFORMACION
        theActorInTheSpotlight().attemptsTo(
                ValidateInsuranceAdditional.loadData(datosAdicionales)
        );
    }


    @And("^se registra una transaccion con (.*), (.*) que se puede reversar.")
    public void seRegistraUnaTransaccionContransacciontransaccionQueSePuedeReversar(String codigoTransaccion, String descripcionTransaccion) {
        ///OBTENER INFORMACION DE TRANSACCIONES
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanTransactionalV2()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansTransactions.loadData()
        );

        ///VALIDAR INFORMACION
        theActorInTheSpotlight().attemptsTo(
                ValidateTransactionCode.loadData(codigoTransaccion, descripcionTransaccion)
        );
    }

    @And("^se valida el monto del seguro en las cuotas (.*), (.*)")
    public void seValidaElMontoDelSeguroEnLasCuotasDatosdatosAdicionales(String adicionalInicial, String adicionalFinal) {
        ///OBTENER INFORMACION DE SERVICIO DE AMORTIZACION
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanAmortizations()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansAmortizations.loadData()
        );

        ///VALIDAR INFORMACION
        theActorInTheSpotlight().attemptsTo(
                ValidateInsuranceAmount.loadData(adicionalInicial, adicionalFinal)
        );
    }

    @Given("que se desea realizar el pago anticipado de préstamos.")
    public void queSeDeseaRealizarElPagoAnticipadoDePréstamos() {

    }
    //-----RENOVACION----//

    @Given("que se desea realizar la renovación de préstamos.")
    public void queSeDeseaRealizaLaRenovacionDePrestamos() {

        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));

    }

    @When("se realiza el pago sin el campo del monto del crédito {string}, con Tipo de Pago Extraordinario {string}")
    public void seRealizaElPagoSinElCampoDelMontoDelCréditoConTipoDePagoExtraordinario(String nroCuotas, String reductionType) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoan()));
        theActorInTheSpotlight().attemptsTo(
                LoanPaymentFeeWithoutAmount.loadData(nroCuotas, reductionType)
        );
    }

    @Then("el API responde el código {int} Conflict, con el mensaje Forma de pago no puede ser cero u forma de pago no puede ser vacia")
    public void elAPIRespondeElCódigoConflictConElMensajeFormaDePagoNoPuedeSerCeroUFormaDePagoNoPuedeSerVacia(int arg0) {
        theActorInTheSpotlight().should(
                seeThatResponse("El código de respuesta es 409",
                        response -> response.statusCode(409))
        );
        theActorInTheSpotlight().should(
                seeThatResponse("El mensaje de error es el esperado",
                        response -> response.body("error[0].message", equalTo("Forma de pago no puede ser cero u forma de pago no puede ser vacia")))
        );
    }


    @Given("se genera un prestamo para el cliente {string} con el monto {string} y el plazo {string} y la TEA {string}")
    public void seGeneraUnPrestamoParaElClienteConElMontoYElPlazoYLaTEA(String codCliente, String montoPrestamo, String plazo, String tea) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangementV5.loadData(montoPrestamo, plazo, tea, codCliente)
        );
    }

    //------ PLANTILLA DE CRONOGRAMA -----------------///


    @Given("que se desea realizar la validacion de los campos del cronograma de pagos")
    public void queSeDeseaRealizarLaValidacionDeLosCamposDelCronogramaDePagos() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
    }

    @Given("se genera un prestamo para el cliente {string} con el monto {string} y el plazo {string} y la TEA {string} \\(cronograma)")
    public void seGeneraUnPrestamoParaElClienteConElMontoYElPlazoYLaTEACronograma(String codCliente, String montoPrestamo, String plazo, String tea) {
        theActorInTheSpotlight().attemptsTo(
                ApiLoansPostArrangementCronograma.loadData(montoPrestamo, plazo, tea, codCliente)
        );
    }

    @Given("se realiza el pago de cuotas para informacion en cronograma")
    public void seRealizaElPagoDeCuotasParaInformacionEnCronogram() {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoan()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanGetNextPayment.loadData()
        );
        Actor actor = OnStage.theActorInTheSpotlight();
        String montoPago1Cuota = actor.recall("loanFee");
        theActorInTheSpotlight().attemptsTo(
                ApiLoanPayment.loadData("true", montoPago1Cuota, "PAGOS", "0", "123456", "P", "N", "D")
        );

        theActorInTheSpotlight().attemptsTo(
                ApiLoanPayment.loadData("true", montoPago1Cuota, "PAGOS", "0", "123456", "P", "N", "D")
        );


    }

    /*
    @When("^se adiciona la informacion del prestamo (.*), (.*), (.*), (.*), (.*), (.*), (.*), (.*) del servicio POST (LoanPayment)")
    public void seAdicionaLaInformacionDelPrestamoNumero_prestamoMontoCodigoCuenta(String prepago, String monto, String formaPago, String moneda, String cuenta, String tipoColeccion, String tipoReduccion, String tipoAplicacion, String servicio) {
=======
    @When("^se ejecuta el pago con la informacion (.*), (.*), (.*), (.*), (.*), (.*), (.*), (.*) del servicio POST (LoanPayment)")
    public void seEjecutaElPagoConLaInformacionDelTypeDelServicioPOSTLoanPayment(String prepago, String monto, String formaPago, String moneda, String cuenta, String tipoColeccion, String tipoReduccion, String tipoAplicacion, String servicio) {
>>>>>>> 2c9bb57328dc1dad38b608efb7af1740b87e9960
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoan()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanPayment.loadData(prepago, monto, formaPago, moneda, cuenta, tipoColeccion, tipoReduccion, tipoAplicacion)
        );
<<<<<<< HEAD

    }
     */
    @Then("se valida la informacion del cronograma en la amortizacion")
    public void seValidaLaInformacionDelCronogramaEnLaAmortizacion() {
        ///OBTENER INFORMACION DE SERVICIO DE AMORTIZACION
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanAmortizations()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansAmortizations.loadData()
        );
        //System.out.println("VLOR 03:"+theActorInTheSpotlight().recall("periodNumber"));
        ///VALIDAR INFORMACION

        theActorInTheSpotlight().attemptsTo(
                ValidateAmortizationsCronograma.loadData()
        );


    }

    @Then("se valida la informacion del cronograma para la TEA de prestamo")
    public void seValidaLaInformacionDelCronogramaParaLaTEADePrestamo() {
        theActorCalled("usuario").whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanByIdentifier.loadData()
        );
        theActorInTheSpotlight().attemptsTo(
                ValidateTEACronograma.loadData()
        );
    }

    @Given("que se desea realizar la validacion del interes moratorio de un prestamo con cuotas vencidas")
    public void queSeDeseaRealizarLaValidacionDelInteresMoratorioDeUnPrestamoConCuotasVencidas() {

    }

    @Then("se valida la informacion del prestamo {string} en el cronograma")
    public void seValidaLaInformacionDelPrestamoEnElCronograma(String numPrestamo) {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.remember("loanNumber", numPrestamo);

        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanAmortizations()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoansAmortizations.loadData()
        );
        theActorInTheSpotlight().attemptsTo(
                ValidateAmortizationsCronogramaMora.loadData()
        );

    }

    @And("se no se tiene autorizacion")
    public void seNoSeTieneAutorizacion() {
        String token = Serenity.sessionVariableCalled("token");
        Serenity.setSessionVariable("token").to(token + "ABC");
    }

    @When("^se envia la informacion del (.*), (.*), (.*), (.*), (.*) al servicio PATCH (LoansPatchActiveBy-identifier)")
    public void seEnviaLaInformacionDelNumeroDePrestamoAlServicioPATCHLoansPatchActive(String paymentForm, String account_uno, String percentage_uno, String account_dos, String percentage_dos, String servicio) {
        theActorInTheSpotlight().whoCan(CallAnApi.at(base.getUrlCobisLoanV2()));
        theActorInTheSpotlight().attemptsTo(
                ApiLoanActiveByIdentifierPatch.loadData(paymentForm, account_uno, percentage_uno, account_dos, percentage_dos)
        );
    }


}

