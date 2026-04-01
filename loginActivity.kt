class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val txtUser = findViewById<EditText>(R.id.etUsuario)
        val txtPass = findViewById<EditText>(R.id.etPassword)

        btnLogin.setOnClickListener {
            val usuario = txtUser.text.toString()
            val password = txtPass.text.toString()

            if (usuario == "admin" && password == "1234") {
                val intent = Intent(this, DashboardActivity::class.java)
                startActivity(intent)
                Toast.makeText(this, "Bienvenido a MenuMaster", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_LONG).show()
            }
        }
    }
}
