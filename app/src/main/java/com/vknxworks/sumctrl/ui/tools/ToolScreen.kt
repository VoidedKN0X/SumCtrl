package com.vknxworks.sumctrl.ui.tools

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vknxworks.sumctrl.R
import com.vknxworks.sumctrl.container
import com.vknxworks.sumctrl.data.NumFmt
import com.vknxworks.sumctrl.data.tools.NumberList
import com.vknxworks.sumctrl.data.tools.WorkMath
import com.vknxworks.sumctrl.ui.components.ChoiceInput
import com.vknxworks.sumctrl.ui.components.CtrlCard
import com.vknxworks.sumctrl.ui.components.CtrlTextField
import com.vknxworks.sumctrl.ui.components.FieldNote
import com.vknxworks.sumctrl.ui.components.NumberInput
import com.vknxworks.sumctrl.ui.components.PickerField
import com.vknxworks.sumctrl.ui.components.PillButton
import com.vknxworks.sumctrl.ui.components.ScreenTopBar
import com.vknxworks.sumctrl.ui.components.SectionLabel
import com.vknxworks.sumctrl.ui.components.largeText
import com.vknxworks.sumctrl.ui.components.rememberNumFmt
import com.vknxworks.sumctrl.ui.components.topDivider
import com.vknxworks.sumctrl.ui.settings.CURRENCIES
import com.vknxworks.sumctrl.ui.settings.currencyLabel
import com.vknxworks.sumctrl.ui.theme.CtrlColors
import com.vknxworks.sumctrl.ui.theme.CtrlShapes
import com.vknxworks.sumctrl.ui.theme.CtrlType
import com.vknxworks.sumctrl.ui.theme.Gutter
import java.math.BigDecimal
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import kotlinx.coroutines.launch

private fun num(s: String): BigDecimal? = NumFmt.parse(s)

@Composable
fun ToolScreen(id: String) {
    val tool = Tool.of(id)
    // The programmer keypad fills the screen instead of a form.
    if (tool == Tool.PROGRAMMER) {
        ProgrammerTool()
        return
    }
    Column(Modifier.fillMaxSize()) {
        ScreenTopBar(stringResource(tool.title))
        Column(
            Modifier
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(start = Gutter, end = Gutter, top = 4.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            val fmt = rememberNumFmt()
            when (tool) {
                Tool.VAT -> VatTool(fmt)
                Tool.DISCOUNT -> DiscountTool(fmt)
                Tool.MARGIN -> MarginTool(fmt)
                Tool.INSTALMENTS -> InstalmentsTool(fmt)
                Tool.PERCENT -> PercentTool(fmt)
                Tool.TIP -> TipTool(fmt)
                Tool.DATES -> DatesTool()
                Tool.LOAN -> LoanTool(fmt)
                Tool.CURRENCY -> CurrencyTool(fmt)
                Tool.STATISTICS -> StatisticsTool(fmt)
                Tool.PROGRAMMER -> Unit
            }
        }
    }
}

// ---------- Statistics ----------

@Composable
private fun ColumnScope.StatisticsTool(fmt: NumFmt) {
    val context = LocalContext.current
    var text by rememberSaveable { mutableStateOf("") }
    val parsed = remember(text) { NumberList.parse(text) }
    val stats = remember(parsed) { NumberList.stats(parsed.numbers) }

    CtrlTextField(
        value = text,
        onValueChange = { text = it.take(NumberList.MAX_LENGTH) },
        label = { Text(stringResource(R.string.stats_numbers)) },
        minLines = 4,
        // The full keyboard: a number pad has no Enter or space to separate them.
        keyboardOptions = KeyboardOptions(autoCorrectEnabled = false),
        modifier = Modifier.fillMaxWidth().heightIn(max = 260.dp),
    )
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        PillButton(
            stringResource(R.string.stats_paste),
            onClick = {
                val clip = context.getSystemService(android.content.ClipboardManager::class.java)?.primaryClip
                val pasted = clip?.takeIf { it.itemCount > 0 }?.getItemAt(0)?.coerceToText(context)?.toString().orEmpty()
                if (pasted.isNotBlank()) text = (if (text.isBlank()) pasted else text.trimEnd() + "\n" + pasted).take(NumberList.MAX_LENGTH)
            },
        )
        if (text.isNotEmpty()) PillButton(stringResource(R.string.stats_clear), onClick = { text = "" }, container = CtrlColors.Surface, content = CtrlColors.Text)
    }
    if (parsed.skipped > 0) FieldNote(pluralStringResource(R.plurals.stats_skipped, parsed.skipped, parsed.skipped))
    if (stats != null) {
        Results {
            ResultRow(stringResource(R.string.stats_mean), fmt.number(stats.mean), emphasis = true)
            ResultRow(stringResource(R.string.stats_count), fmt.number(BigDecimal(stats.count)))
            ResultRow(stringResource(R.string.stats_sum), fmt.result(stats.sum))
            ResultRow(stringResource(R.string.stats_median), fmt.number(stats.median))
            ResultRow(stringResource(R.string.stats_lowest), fmt.result(stats.lowest))
            ResultRow(stringResource(R.string.stats_highest), fmt.result(stats.highest))
            ResultRow(stringResource(R.string.stats_deviation_sample), stats.deviationSample?.let { fmt.number(it) } ?: "—")
            ResultRow(stringResource(R.string.stats_deviation_all), fmt.number(stats.deviationAll))
        }
    }
    FieldNote(stringResource(R.string.stats_note))
}

// ---------- VAT ----------

@Composable
private fun ColumnScope.VatTool(fmt: NumFmt) {
    val settings by LocalContext.current.container.settings.settings.collectAsStateWithLifecycle()
    var amount by rememberSaveable { mutableStateOf("") }
    var typed by rememberSaveable { mutableStateOf<String?>(null) }
    val rate = typed ?: settings.vatRate
    var includes by rememberSaveable { mutableStateOf(false) }

    Chips(
        listOf(false to stringResource(R.string.vat_add), true to stringResource(R.string.vat_remove)),
        includes,
    ) { includes = it }
    NumberInput(stringResource(if (includes) R.string.vat_amount_incl else R.string.vat_amount_excl), amount, { amount = it }, suffix = fmt.currency)
    SectionLabel(stringResource(R.string.vat_rate))
    Chips(listOf("21", "12", "6", "0").map { it to "$it %" }, rate) { typed = it }
    NumberInput(stringResource(R.string.vat_rate_custom), rate, { typed = it }, suffix = "%")

    val a = num(amount)
    val r = num(rate)
    // A negative rate gives no result; runCatching is a safety net so odd input never closes the app.
    val v = if (a != null && r != null) runCatching { WorkMath.vat(a, r, includes) }.getOrNull() else null
    if (v != null && r != null) {
        Results {
            ResultRow(stringResource(R.string.vat_excl), fmt.money(v.excl), emphasis = includes)
            ResultRow(stringResource(R.string.vat_vat, fmt.percent(r)), fmt.money(v.vat))
            ResultRow(stringResource(R.string.vat_incl), fmt.money(v.incl), emphasis = !includes)
        }
    }
    FieldNote(stringResource(R.string.vat_note))
}

// ---------- Discount ----------

@Composable
private fun ColumnScope.DiscountTool(fmt: NumFmt) {
    var price by rememberSaveable { mutableStateOf("") }
    var first by rememberSaveable { mutableStateOf("") }
    var second by rememberSaveable { mutableStateOf("") }

    NumberInput(stringResource(R.string.discount_price), price, { price = it }, suffix = fmt.currency)
    NumberInput(stringResource(R.string.discount_percent), first, { first = it }, suffix = "%")
    Chips(listOf("5", "10", "15", "20", "25", "30", "50").map { it to "$it %" }, first) { first = it }
    NumberInput(stringResource(R.string.discount_extra), second, { second = it }, suffix = "%", placeholder = "0")

    val p = num(price)
    val f = num(first) ?: BigDecimal.ZERO
    val s = num(second) ?: BigDecimal.ZERO
    if (p != null) {
        val d = WorkMath.discount(p, f, s)
        Results {
            ResultRow(stringResource(R.string.discount_final), fmt.money(d.final), emphasis = true)
            ResultRow(stringResource(R.string.discount_saved), fmt.money(d.saved))
            if (s.signum() != 0) ResultRow(stringResource(R.string.discount_effective), fmt.percent(d.effectivePercent))
        }
    }
    FieldNote(stringResource(R.string.discount_note))
}

// ---------- Margin ----------

private enum class MarginMode { PRICE, MARGIN, MARKUP }

@Composable
private fun ColumnScope.MarginTool(fmt: NumFmt) {
    var mode by rememberSaveable { mutableStateOf(MarginMode.PRICE) }
    var cost by rememberSaveable { mutableStateOf("") }
    var second by rememberSaveable { mutableStateOf("") }

    Chips(
        listOf(
            MarginMode.PRICE to stringResource(R.string.margin_mode_price),
            MarginMode.MARGIN to stringResource(R.string.margin_mode_margin),
            MarginMode.MARKUP to stringResource(R.string.margin_mode_markup),
        ),
        mode,
    ) { mode = it }
    NumberInput(stringResource(R.string.margin_cost), cost, { cost = it }, suffix = fmt.currency)
    when (mode) {
        MarginMode.PRICE -> NumberInput(stringResource(R.string.margin_price), second, { second = it }, suffix = fmt.currency)
        MarginMode.MARGIN -> NumberInput(stringResource(R.string.margin_margin), second, { second = it }, suffix = "%")
        MarginMode.MARKUP -> NumberInput(stringResource(R.string.margin_markup), second, { second = it }, suffix = "%")
    }

    val c = num(cost)
    val x = num(second)
    if (c != null && x != null) {
        val m = when (mode) {
            MarginMode.PRICE -> WorkMath.marginFromPrice(c, x)
            MarginMode.MARGIN -> WorkMath.priceForMargin(c, x)
            MarginMode.MARKUP -> WorkMath.priceForMarkup(c, x)
        }
        if (m == null) {
            FieldNote(stringResource(R.string.margin_impossible))
        } else {
            Results {
                ResultRow(stringResource(R.string.margin_price), fmt.money(m.price), emphasis = mode != MarginMode.PRICE)
                ResultRow(stringResource(R.string.margin_profit), fmt.money(m.profit), emphasis = mode == MarginMode.PRICE)
                ResultRow(stringResource(R.string.margin_margin), m.marginPercent?.let { fmt.percent(it) } ?: "—")
                ResultRow(stringResource(R.string.margin_markup), m.markupPercent?.let { fmt.percent(it) } ?: "—")
            }
        }
    }
    FieldNote(stringResource(R.string.margin_note))
}

// ---------- Instalments ----------

@Composable
private fun ColumnScope.InstalmentsTool(fmt: NumFmt) {
    var price by rememberSaveable { mutableStateOf("") }
    var down by rememberSaveable { mutableStateOf("") }
    var months by rememberSaveable { mutableStateOf("12") }
    var rate by rememberSaveable { mutableStateOf("0") }

    NumberInput(stringResource(R.string.inst_price), price, { price = it }, suffix = fmt.currency)
    NumberInput(stringResource(R.string.inst_down), down, { down = it }, suffix = fmt.currency, placeholder = "0")
    NumberInput(stringResource(R.string.inst_months), months, { months = it }, decimals = false)
    Chips(listOf("3", "6", "10", "12", "24", "36", "48").map { it to it }, months) { months = it }
    NumberInput(stringResource(R.string.inst_rate), rate, { rate = it }, suffix = "%")

    val p = num(price)
    val d = num(down) ?: BigDecimal.ZERO
    val n = months.toIntOrNull()
    val r = num(rate) ?: BigDecimal.ZERO
    if (p != null && n != null) {
        // Null (and the "impossible" note) for a negative rate or too many months; runCatching as a safety net.
        val i = runCatching { WorkMath.instalments(p, d, n, r) }.getOrNull()
        if (i == null) {
            FieldNote(stringResource(R.string.inst_impossible, WorkMath.MAX_LOAN_MONTHS))
        } else {
            Results {
                ResultRow(stringResource(R.string.inst_monthly, n), fmt.money(i.monthly), emphasis = true)
                ResultRow(stringResource(R.string.inst_financed), fmt.money(i.financed))
                ResultRow(stringResource(R.string.inst_total), fmt.money(i.total))
                ResultRow(stringResource(R.string.inst_interest), fmt.money(i.interest))
            }
        }
    }
    FieldNote(stringResource(R.string.inst_note))
}

// ---------- Percentages ----------

@Composable
private fun ColumnScope.PercentTool(fmt: NumFmt) {
    var a1 by rememberSaveable { mutableStateOf("") }
    var b1 by rememberSaveable { mutableStateOf("") }
    var a2 by rememberSaveable { mutableStateOf("") }
    var b2 by rememberSaveable { mutableStateOf("") }
    var a3 by rememberSaveable { mutableStateOf("") }
    var b3 by rememberSaveable { mutableStateOf("") }

    PercentCard(
        stringResource(R.string.pct_of_title),
        stringResource(R.string.pct_of_a), a1, { a1 = it }, "%",
        stringResource(R.string.pct_of_b), b1, { b1 = it },
    ) {
        val x = num(a1)
        val y = num(b1)
        if (x != null && y != null) fmt.number(WorkMath.percentOf(x, y)) else null
    }
    PercentCard(
        stringResource(R.string.pct_what_title),
        stringResource(R.string.pct_what_a), a2, { a2 = it }, null,
        stringResource(R.string.pct_what_b), b2, { b2 = it },
    ) {
        val x = num(a2)
        val y = num(b2)
        if (x != null && y != null) WorkMath.whatPercent(x, y)?.let { fmt.percent(it) } ?: "—" else null
    }
    PercentCard(
        stringResource(R.string.pct_change_title),
        stringResource(R.string.pct_change_a), a3, { a3 = it }, null,
        stringResource(R.string.pct_change_b), b3, { b3 = it },
    ) {
        val x = num(a3)
        val y = num(b3)
        if (x != null && y != null) {
            WorkMath.change(x, y)?.let { (if (it.signum() > 0) "+" else "") + fmt.percent(it) } ?: "—"
        } else {
            null
        }
    }
}

@Composable
private fun PercentCard(
    title: String,
    aLabel: String,
    a: String,
    onA: (String) -> Unit,
    aSuffix: String?,
    bLabel: String,
    b: String,
    onB: (String) -> Unit,
    result: () -> String?,
) {
    CtrlCard(Modifier.fillMaxWidth()) {
        SectionLabel(title)
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            NumberInput(aLabel, a, onA, Modifier.weight(1f), suffix = aSuffix)
            NumberInput(bLabel, b, onB, Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        Text(
            result() ?: "—",
            style = CtrlType.Readout.copy(fontSize = MaterialTheme.typography.headlineMedium.fontSize),
            color = CtrlColors.Text,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

// ---------- Tip and split ----------

@Composable
private fun ColumnScope.TipTool(fmt: NumFmt) {
    var bill by rememberSaveable { mutableStateOf("") }
    var tip by rememberSaveable { mutableStateOf("10") }
    var people by rememberSaveable { mutableStateOf("2") }

    NumberInput(stringResource(R.string.tip_bill), bill, { bill = it }, suffix = fmt.currency)
    NumberInput(stringResource(R.string.tip_percent), tip, { tip = it }, suffix = "%")
    Chips(listOf("0", "5", "10", "12", "15", "20").map { it to "$it %" }, tip) { tip = it }
    NumberInput(stringResource(R.string.tip_people), people, { people = it }, decimals = false)
    Chips(listOf("1", "2", "3", "4", "5", "6", "8").map { it to it }, people) { people = it }

    val b = num(bill)
    val p = num(tip) ?: BigDecimal.ZERO
    val n = people.toIntOrNull()
    if (b != null && n != null) {
        val t = WorkMath.tip(b, p, n)
        if (t == null) {
            FieldNote(stringResource(R.string.tip_no_people))
        } else {
            Results {
                ResultRow(stringResource(R.string.tip_each), fmt.money(t.perPersonRounded), emphasis = true)
                ResultRow(stringResource(R.string.tip_tip), fmt.money(t.tip))
                ResultRow(stringResource(R.string.tip_total), fmt.money(t.total))
                if (n > 1 && t.paidRounded.compareTo(t.total.setScale(2, java.math.RoundingMode.HALF_UP)) != 0) {
                    ResultRow(stringResource(R.string.tip_paid_rounded, n), fmt.money(t.paidRounded))
                }
            }
        }
    }
    FieldNote(stringResource(R.string.tip_note))
}

// ---------- Date difference ----------

@Composable
private fun ColumnScope.DatesTool() {
    val today = remember { LocalDate.now().toEpochDay() }
    var from by rememberSaveable { mutableStateOf(today) }
    var to by rememberSaveable { mutableStateOf(today) }
    var picking by rememberSaveable { mutableStateOf(0) }
    val dateFmt = remember { DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL) }

    PickerField(stringResource(R.string.dates_from), LocalDate.ofEpochDay(from).format(dateFmt), onClick = { picking = 1 }, icon = Icons.Outlined.Event)
    PickerField(stringResource(R.string.dates_to), LocalDate.ofEpochDay(to).format(dateFmt), onClick = { picking = 2 }, icon = Icons.Outlined.Event)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        PillButton(stringResource(R.string.dates_today_from), onClick = { from = today })
        PillButton(stringResource(R.string.dates_today_to), onClick = { to = today })
        PillButton(stringResource(R.string.dates_swap), onClick = { val f = from; from = to; to = f })
    }

    val d = WorkMath.dateDiff(LocalDate.ofEpochDay(from), LocalDate.ofEpochDay(to))
    val res = LocalContext.current.resources
    Results {
        ResultRow(stringResource(R.string.dates_days), res.getQuantityString(R.plurals.days, d.days.toInt().let { kotlin.math.abs(it) }, d.days), emphasis = true)
        ResultRow(
            stringResource(R.string.dates_weeks),
            res.getQuantityString(R.plurals.weeks, d.weeks.toInt(), d.weeks) + " + " + res.getQuantityString(R.plurals.days, d.weekDays.toInt(), d.weekDays),
        )
        ResultRow(
            stringResource(R.string.dates_period),
            listOf(
                res.getQuantityString(R.plurals.years, d.period.years, d.period.years),
                res.getQuantityString(R.plurals.months, d.period.months, d.period.months),
                res.getQuantityString(R.plurals.days, d.period.days, d.period.days),
            ).joinToString(", "),
        )
        ResultRow(stringResource(R.string.dates_workdays), res.getQuantityString(R.plurals.days, d.workdays.toInt(), d.workdays))
    }
    FieldNote(stringResource(R.string.dates_note))

    if (picking != 0) {
        val state = rememberDatePickerState(initialSelectedDateMillis = (if (picking == 1) from else to) * DAY_MS)
        DatePickerDialog(
            onDismissRequest = { picking = 0 },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let { ms -> if (picking == 1) from = ms / DAY_MS else to = ms / DAY_MS }
                    picking = 0
                }) { Text(stringResource(R.string.lock_ok)) }
            },
            dismissButton = { TextButton(onClick = { picking = 0 }) { Text(stringResource(R.string.cancel)) } },
        ) {
            // On a phone on its side the last weeks lay under the buttons.
            DatePicker(state, Modifier.verticalScroll(rememberScrollState()))
        }
    }
}

private const val DAY_MS = 86_400_000L

// ---------- Loan table ----------

@Composable
private fun ColumnScope.LoanTool(fmt: NumFmt) {
    var amount by rememberSaveable { mutableStateOf("") }
    var rate by rememberSaveable { mutableStateOf("") }
    var months by rememberSaveable { mutableStateOf("60") }
    var showAll by rememberSaveable { mutableStateOf(false) }

    NumberInput(stringResource(R.string.loan_amount), amount, { amount = it }, suffix = fmt.currency)
    NumberInput(stringResource(R.string.inst_rate), rate, { rate = it }, suffix = "%")
    NumberInput(stringResource(R.string.inst_months), months, { months = it }, decimals = false)
    Chips(listOf("12", "24", "36", "48", "60", "120", "240", "300").map { it to it }, months) { months = it }

    val a = num(amount)
    val r = num(rate) ?: BigDecimal.ZERO
    val n = months.toIntOrNull()
    if (a != null && n != null) {
        val loan = remember(a, r, n) { runCatching { WorkMath.loan(a, r, n) }.getOrNull() }
        if (loan == null) {
            FieldNote(stringResource(R.string.loan_impossible, WorkMath.MAX_LOAN_MONTHS))
        } else {
            Results {
                ResultRow(stringResource(R.string.inst_monthly, n), fmt.money(loan.payment), emphasis = true)
                ResultRow(stringResource(R.string.inst_total), fmt.money(loan.totalPaid))
                ResultRow(stringResource(R.string.inst_interest), fmt.money(loan.totalInterest))
            }
            SectionLabel(stringResource(R.string.loan_table))
            val shown = if (showAll) loan.rows else loan.rows.take(LOAN_ROWS_FIRST)
            CtrlCard(Modifier.fillMaxWidth(), padding = androidx.compose.foundation.layout.PaddingValues(0.dp)) {
                LoanTable(remember(shown, fmt) {
                    shown.map { row ->
                        listOf(row.month.toString()) +
                            listOf(row.payment, row.interest, row.principal, row.balance).map { fmt.grouped(it.toPlainString()) }
                    }
                })
            }
            if (!showAll && loan.rows.size > LOAN_ROWS_FIRST) {
                PillButton(stringResource(R.string.loan_show_all, loan.rows.size), onClick = { showAll = true })
            }
        }
    }
    FieldNote(stringResource(R.string.loan_note))
}

private const val LOAN_ROWS_FIRST = 24

/**
 * The months under each other, every column as wide as what stands in it. Where the five don't fit next to each other
 * (large text, large amounts), each month names its amounts itself.
 */
@Composable
private fun LoanTable(rows: List<List<String>>) {
    val heads = listOf(R.string.loan_col_month, R.string.loan_col_payment, R.string.loan_col_interest, R.string.loan_col_principal, R.string.loan_col_balance)
        .map { stringResource(it) }
    val measurer = rememberTextMeasurer()
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        // One pixel more: a measured width is rounded.
        val widths = heads.mapIndexed { i, head ->
            1 + maxOf(
                measurer.measure(head, CtrlType.Label, maxLines = 1).size.width,
                measurer.measure(rows.maxByOrNull { it[i].length }?.get(i).orEmpty(), CtrlType.Data, maxLines = 1).size.width,
            )
        }
        // The padding at both sides, and the space between the columns.
        val fits = widths.sum() + with(LocalDensity.current) { (24.dp + LOAN_GAP * 4).roundToPx() } <= constraints.maxWidth
        Column(Modifier.fillMaxWidth()) {
            if (fits) LoanLine(heads, widths, header = true)
            rows.forEach { if (fits) LoanLine(it, widths) else LoanMonth(it, heads) }
        }
    }
}

private val LOAN_GAP = 8.dp

@Composable
private fun LoanMonth(cells: List<String>, heads: List<String>) {
    Column(Modifier.fillMaxWidth().topDivider().padding(horizontal = 16.dp, vertical = 10.dp)) {
        Text(cells[0], style = CtrlType.LabelStrong, color = CtrlColors.AccentText)
        for (i in 1..4) {
            FlowRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(heads[i], style = MaterialTheme.typography.bodyMedium, color = CtrlColors.Muted)
                Text(cells[i], style = CtrlType.Data, color = CtrlColors.Text)
            }
        }
    }
}

@Composable
private fun LoanLine(cells: List<String>, widths: List<Int>, header: Boolean = false) {
    val style = if (header) CtrlType.Label else CtrlType.Data
    val color = if (header) CtrlColors.Muted else CtrlColors.Text
    Row(Modifier.fillMaxWidth().topDivider().padding(horizontal = 12.dp, vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        cells.forEachIndexed { i, cell ->
            Text(
                cell, style = style, color = color, textAlign = if (i == 0) TextAlign.Start else TextAlign.End, maxLines = 1,
                modifier = Modifier.width(with(LocalDensity.current) { widths[i].toDp() }),
            )
        }
    }
}

// ---------- Currency with your own rate ----------

@Composable
private fun ColumnScope.CurrencyTool(fmt: NumFmt) {
    val c = LocalContext.current.container
    val settings by c.settings.settings.collectAsStateWithLifecycle()
    var amount by rememberSaveable { mutableStateOf("") }
    // Typed here and saved in the background, so the field never waits for storage. Until then the saved one, which may still
    // have to be read: only what was typed is ever saved.
    var typed by rememberSaveable { mutableStateOf<String?>(null) }
    val rate = typed ?: settings.fxRate
    fun set(t: (com.vknxworks.sumctrl.data.settings.AppSettings) -> com.vknxworks.sumctrl.data.settings.AppSettings) =
        c.appScope.launch { c.settings.update(transform = t) }

    val options = (CURRENCIES + listOf(settings.fxFrom, settings.fxTo)).distinct().map { it to currencyLabel(it) }
    ChoiceInput(stringResource(R.string.fx_from), options, settings.fxFrom) { code -> set { it.copy(fxFrom = code) } }
    ChoiceInput(stringResource(R.string.fx_to), options, settings.fxTo) { code -> set { it.copy(fxTo = code) } }
    // The rate is saved as you type it, so it's still there next time.
    NumberInput(
        stringResource(R.string.fx_rate, settings.fxFrom, settings.fxTo),
        rate,
        { r ->
            typed = r
            set { it.copy(fxRate = r) }
        },
        suffix = settings.fxTo,
    )
    NumberInput(stringResource(R.string.fx_amount), amount, { amount = it }, suffix = settings.fxFrom)
    PillButton(stringResource(R.string.fx_swap), onClick = {
        // The other way round: the rate becomes 1 ÷ rate (10 significant digits).
        val inverse = num(rate)?.let { WorkMath.inverseRate(it) }
            ?.round(java.math.MathContext(10))?.stripTrailingZeros()?.toPlainString()
        if (inverse != null) typed = inverse
        val newRate = typed
        set { it.copy(fxFrom = it.fxTo, fxTo = it.fxFrom, fxRate = newRate ?: it.fxRate) }
    })

    val a = num(amount)
    val r = num(rate)
    if (r != null) {
        Results {
            if (a != null) {
                ResultRow("${fmt.number(a)} ${settings.fxFrom}", "${fmt.number(WorkMath.convert(a, r))} ${settings.fxTo}", emphasis = true)
            }
            ResultRow("1 ${settings.fxFrom}", "${fmt.number(r)} ${settings.fxTo}")
            WorkMath.inverseRate(r)?.let { inv -> ResultRow("1 ${settings.fxTo}", "${fmt.number(inv, 8)} ${settings.fxFrom}") }
        }
    }
    FieldNote(stringResource(R.string.fx_note))
}

// ---------- Shared pieces ----------

@Composable
private fun <T> Chips(options: List<Pair<T, String>>, selected: T, onPick: (T) -> Unit) {
    Row(
        Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        options.forEach { (value, label) ->
            val on = value == selected
            Box(
                Modifier
                    .heightIn(min = 40.dp)
                    .clip(CtrlShapes.Chip)
                    .background(if (on) CtrlColors.Accent else CtrlColors.Surface)
                    .border(1.dp, if (on) CtrlColors.Accent else CtrlColors.ControlOutline, CtrlShapes.Chip)
                    .clickable { onPick(value) }
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(label, style = CtrlType.LabelStrong, color = if (on) CtrlColors.OnAccent else CtrlColors.Text)
            }
        }
    }
}

@Composable
private fun Results(content: @Composable ColumnScope.() -> Unit) {
    CtrlCard(Modifier.fillMaxWidth().padding(top = 4.dp), padding = androidx.compose.foundation.layout.PaddingValues(0.dp), content = content)
}

@Composable
private fun ResultRow(label: String, value: String, emphasis: Boolean = false) {
    val name = @Composable { modifier: Modifier ->
        Text(label, style = MaterialTheme.typography.bodyMedium, color = if (emphasis) CtrlColors.Text else CtrlColors.Muted, modifier = modifier)
    }
    val result = @Composable { modifier: Modifier ->
        Text(
            value,
            style = if (emphasis) CtrlType.Readout.copy(fontSize = MaterialTheme.typography.headlineSmall.fontSize) else CtrlType.Data.copy(fontSize = MaterialTheme.typography.bodyLarge.fontSize),
            color = if (emphasis) CtrlColors.AccentText else CtrlColors.Text,
            textAlign = TextAlign.End,
            modifier = modifier,
        )
    }
    val around = Modifier.fillMaxWidth().topDivider().padding(horizontal = 16.dp, vertical = if (emphasis) 16.dp else 12.dp)
    // With large text a long result left the name so little room that it stood there letter by letter.
    if (largeText()) {
        Column(around) {
            name(Modifier)
            result(Modifier.fillMaxWidth())
        }
    } else {
        Row(around, verticalAlignment = Alignment.CenterVertically) {
            name(Modifier.weight(1f))
            result(Modifier)
        }
    }
}
