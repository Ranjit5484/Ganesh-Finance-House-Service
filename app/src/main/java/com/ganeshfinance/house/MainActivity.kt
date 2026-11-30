package com.ganeshfinance.house

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showLogin()
    }

    private fun base(title: String) {
        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(24))
            setBackgroundColor(0xFFF5F7FA.toInt())
        }
        scroll.addView(content)
        setContentView(scroll)
        text(title, 25, true)
        text("GANESH FINANCE HOUSE SERVICE", 12, true)
        space(18)
    }

    private fun text(value: String, size: Int, bold: Boolean = false) {
        content.addView(TextView(this).apply {
            text = value; textSize = size.toFloat()
            setTextColor(0xFF172B4D.toInt())
            if (bold) typeface = Typeface.DEFAULT_BOLD
            setPadding(0, dp(5), 0, dp(5))
        })
    }

    private fun field(hint: String): EditText {
        val e = EditText(this).apply {
            this.hint = hint; textSize = 16f; singleLine = true
            setPadding(dp(12), dp(8), dp(12), dp(8))
            setBackgroundColor(0xFFFFFFFF.toInt())
        }
        content.addView(e, ViewGroup.LayoutParams(-1, dp(52)))
        space(10)
        return e
    }

    private fun button(label: String, action: () -> Unit) {
        content.addView(Button(this).apply {
            text = label; setOnClickListener { action() }
        }, ViewGroup.LayoutParams(-1, dp(52)))
        space(8)
    }

    private fun space(h: Int) {
        content.addView(android.view.View(this), ViewGroup.LayoutParams(1, dp(h)))
    }

    private fun showLogin() {
        base("Welcome")
        text("Owner / Manager Login", 18, true)
        val user = field("Username")
        val pass = field("Password")
        button("Login") {
            if (user.text.isBlank() || pass.text.isBlank()) {
                Toast.makeText(this, "Username aur password bharein", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Demo login only — secure backend abhi connect nahi hai", Toast.LENGTH_LONG).show()
                showDashboard()
            }
        }
        text("Demo prototype: real authentication enabled nahi hai.", 13)
    }

    private fun showDashboard() {
        base("Dashboard")
        text("Loan & Customer Management", 18, true)
        button("New Customer Registration") { showCustomer() }
        button("Loan Application") { showLoan() }
        button("KYC & CIBIL Review") { showKyc() }
        button("EMI / Repayment") { showEmi() }
        button("Reports") { showReports() }
        button("Logout") { showLogin() }
    }

    private fun showCustomer() {
        base("Customer Registration")
        field("Full name")
        field("Mobile number")
        field("Address")
        field("PAN number (demo field)")
        field("Aadhaar number (demo field)")
        button("Save Customer") { Toast.makeText(this, "Demo only: data is not saved", Toast.LENGTH_LONG).show() }
        button("Back") { showDashboard() }
    }

    private fun showLoan() {
        base("Loan Application")
        field("Customer ID")
        field("Loan amount (₹)")
        field("Tenure (days)")
        field("Purpose")
        text("Illustrative example", 17, true)
        text("Principal ₹9,000 | Expense deduction ₹1,920 | Net disbursement ₹7,080 | 15-day interest ₹1,080 | Total repayment ₹10,080", 14)
        button("Submit Application") { Toast.makeText(this, "Demo only: application not submitted", Toast.LENGTH_LONG).show() }
        button("Back") { showDashboard() }
    }

    private fun showKyc() {
        base("KYC & CIBIL Review")
        text("PAN / Aadhaar verification and CIBIL report review", 17, true)
        text("This prototype does not connect to UIDAI, PAN services, or a credit bureau. Use authorized providers and customer consent before production.", 14)
        field("Verification reference")
        button("Mark for Manager Review") { Toast.makeText(this, "Demo status only", Toast.LENGTH_SHORT).show() }
        button("Back") { showDashboard() }
    }

    private fun showEmi() {
        base("EMI / Repayment")
        field("Customer / Loan ID")
        field("Amount received (₹)")
        field("Payment reference")
        button("Record Payment") { Toast.makeText(this, "Demo only: payment not collected or stored", Toast.LENGTH_LONG).show() }
        button("Back") { showDashboard() }
    }

    private fun showReports() {
        base("Reports")
        text("Report sections", 18, true)
        text("• Active loans\n• Pending approvals\n• EMI collections\n• Overdue accounts\n• Customer list", 16)
        text("Reports require a secure database and backend in the production version.", 14)
        button("Back") { showDashboard() }
    }
}
