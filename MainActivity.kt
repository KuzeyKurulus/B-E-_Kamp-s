package com.example.be_kamps
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.be_kamps.ui.theme.BŞEÜ_KampüsTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextButton
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.sp
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.Alignment
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BŞEÜ_KampüsTheme {
                UygulamaAkisi()
            }
        }
    }
}
@Composable
fun UygulamaAkisi() {
    var aktifEkran by remember { mutableStateOf("hosgeldin") }
    var kullaniciadi by remember {mutableStateOf("Kuzey Kuruluş")}
    var bolum by remember {mutableStateOf("Bilgisayar Programcılığı")}
    when (aktifEkran) {

        "hosgeldin" -> HosgeldinEkrani(
            onGirisTikla = {
                aktifEkran = "giris"
            },
            onKayitTikla = {
                aktifEkran = "kayit ol"
            }
        )

        "giris" -> GirisEkrani(
            onGeriTikla = {
                aktifEkran = "hosgeldin"
            },
            onGirisBasarili = {
                aktifEkran = "ana sayfa"
            }
        )

        "kayit ol" -> KayitEkrani(
            onGeriTikla = {
                aktifEkran = "hosgeldin"
            }
        )

        "ana sayfa" -> AnasayfaEkrani(
            kullaniciadi = kullaniciadi,
            bolum = bolum,
            onProfilGuncelle = { yeniAd, yeniBolum ->
                kullaniciadi = yeniAd
                bolum = yeniBolum
            },
            onCikis = {
                aktifEkran = "hosgeldin"
            },
            onToplulukTikla = {
                aktifEkran = "topluluk"
            }
        )
        "topluluk" -> ToplulukEkrani(
            onGeriTikla = {
                aktifEkran = "ana sayfa"
            }
        )
    }
}
@Composable
fun AnasayfaEkrani(
    kullaniciadi: String,
    bolum: String,
    onProfilGuncelle: (String, String) -> Unit,
    onCikis: () -> Unit,
    onToplulukTikla: () -> Unit
) {
    var seciliSekme by remember { mutableStateOf("Anasayfa") }
    var mesaj1Okundu by remember { mutableStateOf(false) }
    var mesaj2Okundu by remember {mutableStateOf(false) }
    val okunmamisMesajSayisi =
        (if (!mesaj1Okundu) 1 else 0) +
                (if (!mesaj2Okundu) 1 else 0)
    Scaffold(
        bottomBar = {
            NavigationBar (
                containerColor = Color.White,
                contentColor = Color(0xFF5535A5),
                tonalElevation = 8.dp
            ){
                NavigationBarItem(
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF5535A5),
                        selectedTextColor = Color(0xFF5535A5),
                        indicatorColor = Color(0xFFE9E1FA),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray
                    ),
                    selected = seciliSekme == "Anasayfa",
                    onClick =  { seciliSekme = "Anasayfa" },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Anasayfa"
                        )
                    },
                    label = {Text("Ana Sayfa")}
                )

                NavigationBarItem(
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF5535A5),
                        selectedTextColor = Color(0xFF5535A5),
                        indicatorColor = Color(0xFFE9E1FA),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray
                    ),
                    selected = seciliSekme == "Derslerim",
                    onClick = {seciliSekme = "Derslerim"},
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Book,
                            contentDescription = "Derslerim"
                        )
                    },
                    label = {Text("Derslerim")}
                )

                NavigationBarItem(
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF5535A5),
                        selectedTextColor = Color(0xFF5535A5),
                        indicatorColor = Color(0xFFE9E1FA),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray
                    ),
                    selected = seciliSekme == "Duyurular",
                    onClick = {seciliSekme = "Duyurular"},
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Campaign,
                            contentDescription = "Duyurular"
                        )
                    },
                    label = {Text("Duyurular")}
                )

                NavigationBarItem(
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF5535A5),
                        selectedTextColor = Color(0xFF5535A5),
                        indicatorColor = Color(0xFFE9E1FA),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray
                    ),
                    selected = seciliSekme == "Profil",
                    onClick = {seciliSekme = "Profil"},
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profil"
                        )
                    },
                    label = {Text("Profil")}
                )
            }
        }
    ){ innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F7FA))
                .padding(innerPadding),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                when (seciliSekme) {
                    "Anasayfa" -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "BŞEÜ KAMPÜS",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF7653C5)
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Merhaba Kuzey",
                                    fontSize = 27.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF25212D)
                                )
                                Text(
                                    text = "Bugün kampüste ne var? ",
                                    fontSize = 14.sp,
                                    color = Color.Gray
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(
                                            Color(0xFFE9E1FA),
                                            CircleShape
                                        )
                                        .clickable{seciliSekme = "Gelen Kutusu"},
                                    contentAlignment = Alignment.Center
                                ){
                                    Icon(
                                        imageVector = Icons.Default.Mail,
                                        contentDescription = "Gelen Kutusu",
                                        tint = Color(0xFF5535A5),
                                        modifier = Modifier.size(28.dp)
                                    )
                                    if (okunmamisMesajSayisi > 0) {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .size(10.dp)
                                                .background(
                                                    Color(0xFF5535A5),
                                                    CircleShape
                                                )
                                        )
                                    }
                                }
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .background(
                                        Color(0xFFE9E1FA),
                                        CircleShape
                                    )
                                    .clickable { seciliSekme = "Profil" },
                                contentAlignment = Alignment.Center

                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Profil",
                                    tint = Color(0xFF5535A5),
                                    modifier = Modifier.size(28.dp)
                                   )
                               }
                          }
                      }
                                Spacer(modifier = Modifier.height(24.dp))

                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(20.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = Color(0xFF5535A5)
                                    ),
                                    elevation = CardDefaults.cardElevation(
                                        defaultElevation = 5.dp
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(20.dp),
                                        verticalArrangement = Arrangement.spacedBy(20.dp)
                                    ) {
                                        Text(
                                            text = "Bugünün Dersleri",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFFE1D5FF)
                                        )

                                        Text(
                                            text = "Ders programın",
                                            fontSize = 21.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White
                                        )

                                        Text(
                                            text = "Yaklaşan derslerini ve ders saatlerini buradan görebileceksin",
                                            fontSize = 14.sp,
                                            color = Color(0xFFE8E1F5)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    KisayolKarti(
                                        baslik = "Duyurular",
                                        aciklama = "Güncel haberler",
                                        emoji = "📢",
                                        modifier = Modifier.weight(1f),
                                        onClick = { seciliSekme = "Duyurular" },
                                    )

                                    KisayolKarti(
                                        baslik = "Yemek Menüsü",
                                        aciklama = "Bugün ne var?",
                                        emoji = "🍽️",
                                        modifier = Modifier.weight(1f),
                                        onClick = { seciliSekme = "Yemek Menüsü" }
                                    )
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    KisayolKarti(
                                        baslik = "Akademik Takvim",
                                        aciklama = "Önemli Tarihler",
                                        emoji = "📅",
                                        modifier = Modifier.weight(1f),
                                        onClick = { seciliSekme = "Akademik Takvim" }
                                    )
                                    KisayolKarti(
                                        baslik = "Derslerim ",
                                        aciklama = "Ders Bilgileri",
                                        emoji = "📚",
                                        modifier = Modifier.weight(1f),
                                        onClick = { seciliSekme = "Derslerim" }
                                    )
                                }
                                Spacer(modifier = Modifier.height(12.dp))

                            KisayolKarti(
                                baslik = "Topluluk",
                                aciklama = "Öğrencilerle paylaş",
                                emoji = "👥",
                                modifier = Modifier.fillMaxWidth(),
                                onClick = onToplulukTikla
                            )
                            }
                    "Gelen Kutusu" -> {
                        Column(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {seciliSekme = "Anasayfa"}
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                        contentDescription = "Geri"
                                    )
                                }
                                Text(
                                    text = "Gelen Kutusu",
                                    fontSize = 27.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = "$okunmamisMesajSayisi okunmamış mesaj",
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        mesaj1Okundu = true
                                        seciliSekme = "Mesaj Detayı 1"
                                    },
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (!mesaj1Okundu) {
                                        Color(0xFFF3EEFF)
                                    }else {
                                        Color.White
                                    }
                                ),
                                elevation = CardDefaults.cardElevation(3.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "ÖĞRENCİ İŞLERİ",
                                            color = Color(0xFF5535A5),
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.weight(1f))
                                        if (!mesaj1Okundu) {
                                            Box(
                                                modifier = Modifier
                                                    .size(9.dp)
                                                    .background(
                                                        Color(0xFF5535A5),
                                                        CircleShape
                                                    )
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = "Bahar Dönemi Bilgilendirmesi",
                                        fontSize = 17.sp,
                                        fontWeight = if (!mesaj1Okundu) {
                                            FontWeight.Bold
                                        } else {
                                            FontWeight.Normal
                                        }
                                    )
                                    Spacer(modifier = Modifier.height(7.dp))
                                    Text(
                                        text = "Bahar dönemi iş yeri uygulaması hakkında bilgilendirme",
                                        fontSize = 14.sp,
                                        color = Color.Gray
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = "12 Aralık",
                                        fontSize = 12.sp,
                                        color = Color.Gray
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable{
                                        mesaj2Okundu = true
                                        seciliSekme = "Mesaj Detayı 2"
                                    },
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (!mesaj2Okundu) {
                                        Color(0xFFF3EEFF)
                                    } else {
                                        Color.White
                                    }
                                ),
                                elevation = CardDefaults.cardElevation(3.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Danışman Hoca",
                                            color = Color(0xFF2196A6),
                                            fontSize = 12.sp,
                                            fontWeight = if (!mesaj2Okundu) {
                                                FontWeight.Bold
                                            } else {
                                                FontWeight.Normal
                                            }
                                        )
                                        Spacer(modifier = Modifier.weight(1f))

                                        if (!mesaj2Okundu) {
                                            Box(
                                                modifier = Modifier
                                                    .size(9.dp)
                                                    .background(
                                                        Color(0xFF2196A6),
                                                        CircleShape
                                                    )
                                            )
                                        }
                                    }
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Text(
                                            text = "Proje Teslim Tarihleri",
                                            fontSize = 17.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(7.dp))
                                        Text(
                                            text = "Dönem projesi teslim tarihleri hakkında...",
                                            fontSize = 14.sp,
                                            color = Color.Gray
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Text(
                                            text = "11 Aralık 2026",
                                            fontSize = 12.sp,
                                            color = Color.Gray
                                        )
                                }
                            }
                        }
                    }
                    "Mesaj Detayı 1" -> {
                        Column(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {seciliSekme = "Gelen Kutusu" }
                                ){
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                        contentDescription = "Geri"
                                    )
                                }

                                Text(
                                    text = "Mesaj Detayı",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(20.dp))

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                ),
                                shape = RoundedCornerShape(18.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp)
                                ) {
                                    Text(
                                        text = "ÖĞRENCİ İŞLERİ",
                                        color = Color(0xFF5535A5),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = "Bahar Dönemi Bilgilendirmesi",
                                        fontSize = 21.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = "12 Aralık 2026",
                                        fontSize = 13.sp,
                                        color = Color.Gray
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(1.dp)
                                            .background(Color(0xFFEAE6F0))
                                    )
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Text(
                                        text = "Bahar dönemi iş yeri uygulaması süreciyle ilgili bilgilendirmeler ve gerekli belgeler üniversitemizin resmi internet sitesi üzerinden paylaşılacaktır.",
                                        fontSize = 15.sp,
                                        lineHeight = 24.sp
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = "Bilgilerinize sunarız. \nÖğrenci İşleri",
                                        fontSize = 15.sp
                                    )
                                }
                            }
                        }
                    }
                    "Mesaj Detayı 2" -> {
                        Column(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {seciliSekme = "Gelen Kutusu" }
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                        contentDescription = "Geri"
                                    )
                                }

                                Text(
                                    text = "Mesaj Detayı",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(20.dp))

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                ),
                                shape = RoundedCornerShape(18.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp)
                                ) {
                                    Text(
                                        text = "DANIŞMAN HOCA",
                                        color = Color(0xFF2196A6),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        text = "Proje Teslim Tarihleri",
                                        fontSize = 21.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = "11 Aralık 2026",
                                        fontSize = 13.sp,
                                        color = Color.Gray
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(1.dp)
                                            .background(Color(0xFFEAE6F0))
                                    )
                                    Spacer(modifier = Modifier.height(20.dp))

                                    Text(
                                        text = "Merhaba öğrenciler,",
                                        fontSize = 15.sp
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        text = "Dönem projesi teslim tarihleri ve proje değerlendirme süreciyle ilgili gerekli bilgilendirmeler ders kapsamında paylaşılacaktır.",
                                        fontSize = 15.sp,
                                        lineHeight = 24.sp
                                    )

                                    Spacer(modifier = Modifier.height(16.dp))

                                    Text(
                                        text = "iyi çalışmalar",
                                        fontSize = 15.sp
                                    )
                                }
                            }

                        }
                    }
                    "Derslerim" -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {seciliSekme = "Anasayfa"}
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                    contentDescription = "Geri"
                                )
                            }
                        Text(
                            text = "Derslerim",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        }
                        Text(
                            text = "Ders programın burada olacak",
                            fontSize = 15.sp,
                            color = Color.Gray
                        )
                    }
                    "Duyurular" -> {
                        Column(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {
                                        seciliSekme = "Anasayfa"
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                        contentDescription = "Geri"
                                    )
                                }

                                Text(
                                    text = "Duyurular",
                                    fontSize = 27.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Üniversiteden en güncel haberler",
                                fontSize = 14.sp,
                                color = Color.Gray
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            // 1. Duyuru
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                ),
                                elevation = CardDefaults.cardElevation(3.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp)
                                ) {
                                    Text(
                                        text = "ÜNİVERSİTE",
                                        color = Color(0xFF5535A5),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = "Üniversite Genel Duyurusu",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = "Üniversitemizle ilgili güncel duyuruları ve gelişmeleri bu alandan takip edebilirsiniz.",
                                        fontSize = 14.sp,
                                        color = Color.Gray
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        text = "12 Aralık 2026",
                                        fontSize = 12.sp,
                                        color = Color.Gray
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(15.dp))

                            // 2. Duyuru
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                ),
                                elevation = CardDefaults.cardElevation(3.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp)
                                ) {
                                    Text(
                                        text = "AKADEMİK",
                                        color = Color(0xFF2196A6),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = "Akademik Takvim Bilgilendirmesi",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = "Dönem içerisindeki sınav ve akademik takvim tarihlerini takip etmeyi unutmayın.",
                                        fontSize = 14.sp,
                                        color = Color.Gray
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        text = "12 Aralık 2026",
                                        fontSize = 12.sp,
                                        color = Color.Gray
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(15.dp))

                            // 3. Duyuru
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                ),
                                elevation = CardDefaults.cardElevation(3.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp)
                                ) {
                                    Text(
                                        text = "ÖĞRENCİ İŞLERİ",
                                        color = Color(0xFFE58A26),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = "Öğrenci İşleri Bilgilendirmesi",
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = "Öğrencilik işlemlerinizle ilgili güncel bilgilendirmeleri takip edebilirsiniz.",
                                        fontSize = 14.sp,
                                        color = Color.Gray
                                    )

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        text = "12 Aralık 2026",
                                        fontSize = 12.sp,
                                        color = Color.Gray
                                    )
                                }
                            }
                        }
                    }
                    "Profil" -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = { seciliSekme = "Anasayfa" }
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                        contentDescription = "Geri"
                                    )
                                }
                                Text(
                                    text = "Profilim",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(35.dp))

                            Box(
                                modifier = Modifier
                                    .size(110.dp)
                                    .background(Color(0xFFE9E1FA), CircleShape),
                                contentAlignment = Alignment.Center
                            ){
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Profil Fotoğrafı",
                                    tint = Color(0xFF5535A5),
                                    modifier = Modifier.size(65.dp)
                                )

                            }
                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = "Kuzey Kuruluş",
                                fontSize = 23.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Bilgisayar Programcılığı",
                                fontSize = 15.sp,
                                color = Color.Gray
                            )

                            Spacer(modifier = Modifier.height(30.dp))

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                ),
                                elevation = CardDefaults.cardElevation(3.dp)
                            ) {
                                Column(modifier = Modifier.padding(18.dp)) {
                                    Text("Öğrenci Bilgileri", fontWeight = FontWeight.Bold)

                                    Spacer(modifier = Modifier.height(15.dp))

                                    Text("Ad Soyad: Kuzey Kuruluş")
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text("Bölüm: Bilgisayar Programcılığı")
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text("Üniversite: Bilecik Şeyh Edebali Üniversitesi")
                                }
                            }
                            Spacer(modifier = Modifier.height(20.dp))

                            Button(
                                onClick = {
                                    seciliSekme = "Profili Düzenle"
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF5535A5)
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("Profili Düzenle")
                            }
                            Spacer(modifier = Modifier.height(12.dp))

                            OutlinedButton(
                                onClick = {
                                    seciliSekme = "Hesap Ayarları"
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.height(8.dp))

                                Text("Hesap Ayarları")

                            }
                            OutlinedButton(
                                onClick = {
                                    seciliSekme = "Çıkış Onayı"
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Default.ExitToApp,
                                    contentDescription = null
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text("Çıkış Yap")
                            }
                        }
                    }
                    "Profili Düzenle" -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {seciliSekme = "Profil"}
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                        contentDescription = "Geri"
                                    )
                                }
                                Text(
                                    text = "Profili Düzenle",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(25.dp))
                            Text(
                                text = "Ad Soyad",
                                fontWeight = FontWeight.Bold
                            )
                            var yeniAd by remember {mutableStateOf(kullaniciadi)}

                            OutlinedTextField(
                                value = yeniAd,
                                onValueChange = {yeniAd = it},
                                modifier = Modifier.fillMaxWidth(),
                                label = {Text("Ad Soyad")},
                                singleLine = true
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Text(
                                text = "Bölüm",
                                fontWeight = FontWeight.Bold
                            )
                            var yeniBolum by remember { mutableStateOf(bolum) }

                            OutlinedTextField(
                                value = yeniBolum,
                                onValueChange = {yeniBolum = it},
                                modifier = Modifier.fillMaxWidth(),
                                label = {Text("Bölüm")},
                                singleLine = true
                            )

                            Spacer(modifier = Modifier.height(30.dp))

                            Button(
                                onClick ={
                                    onProfilGuncelle(yeniAd, yeniBolum)
                                    seciliSekme = "Profil"
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF5535A5)
                                )
                            ) {
                                Text("Değişiklikleri Kaydet")
                            }
                        }
                    }
                    "Hesap Ayarları" -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = {
                                        seciliSekme = "Profil"
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                        contentDescription = "Geri"
                                    )
                                }

                                Text(
                                    text = "Hesap Ayarları",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                                Spacer(modifier = Modifier.height(25.dp))

                                Text(
                                    text = "E-posta Adresi",
                                    fontWeight = FontWeight.Bold
                                )
                                OutlinedTextField(
                                    value = "kullanici@ogrenci.bilecik.edu.tr",
                                    onValueChange = {},
                                    modifier = Modifier.fillMaxWidth(),
                                    readOnly = true,
                                    label = {Text("E-posta")},
                                    singleLine = true
                                )
                                
                                Spacer(modifier = Modifier.height(25.dp))

                                Text(
                                    text = "Şifre Değiştirme",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                var yeniSifre by remember {mutableStateOf("")}
                                var sifreTekrar by remember {mutableStateOf("")}
                                var sifreHata by remember {mutableStateOf(false)}
                                var sifreMesaji by remember {mutableStateOf("")}

                                OutlinedTextField(
                                    value = yeniSifre,
                                    onValueChange = {yeniSifre = it},
                                    modifier = Modifier.fillMaxWidth(),
                                    label = {Text("Yeni Şifre")},
                                    singleLine = true,
                                    visualTransformation = PasswordVisualTransformation()
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                OutlinedTextField(
                                    value = sifreTekrar,
                                    onValueChange = {sifreTekrar = it},
                                    modifier = Modifier.fillMaxWidth(),
                                    label = {Text("Yeni Şifre Tekrar")},
                                    singleLine = true,
                                    visualTransformation = PasswordVisualTransformation()
                                )

                                Spacer(modifier = Modifier.height(20.dp))

                                Button(
                                    onClick = {
                                        when {
                                            yeniSifre.isBlank() || sifreTekrar.isBlank() -> {
                                                sifreMesaji = "Lütfen bütün alanları doldurun."
                                                sifreHata = true
                                            }

                                            yeniSifre.length < 6 -> {
                                                sifreMesaji = "Şifre en az 6 karakter olmalı."
                                                sifreHata = true
                                            }

                                            yeniSifre != sifreTekrar -> {
                                                sifreMesaji = "Şifreler birbirleriyle eşleşmiyor."
                                                sifreHata = true
                                            }
                                            
                                            else -> {
                                                sifreMesaji = "Şifre bilgileri doğrulandı."
                                                sifreHata = false
                                            }
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF5535A5)
                                    )
                                ){
                                    Text("Şifreyi Güncelle")
                                }
                            if (sifreMesaji.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = sifreMesaji,
                                    color = if (sifreHata) Color.Red else Color(0xFF5535A5),
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                    "Çıkış Onayı" -> {
                        AlertDialog(
                            onDismissRequest = {
                                seciliSekme = "Profil"
                            },
                            title = {
                                Text("Çıkış Yap")
                            },
                            text = {
                                Text("Hesabından çıkış yapmak istediğine emin misin?")
                            },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        onCikis()
                                    }
                                ) {
                                    Text("Evet, Çıkış Yap")
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = {
                                        seciliSekme = "Profil"
                                    }
                                ) {
                                    Text("Vazgeç")
                                }
                            }
                        )
                    }

                    "Yemek Menüsü" -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {seciliSekme = "Anasayfa"}
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                    contentDescription = "Geri"
                                )
                            }
                            Text(
                                text = "Yemek Menüsü",
                                fontSize = 27.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "Günlük yemek listesi burada olacak",
                            fontSize = 15.sp,
                            color = Color.Gray
                        )
                    }
                    "Akademik Takvim" -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {seciliSekme = "Anasayfa"}
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Default.ArrowBack,
                                    contentDescription = "Geri"
                                )
                            }
                            Text(
                                text = "Akademik Takvim",
                                fontSize = 27.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "Üniversitenin önemli tarihleri burada olacak",
                            fontSize = 15.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun KisayolKarti(
    baslik: String,
    aciklama: String,
    emoji: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
){
    Card(
        modifier = modifier
            .height(135.dp)
            .clickable{ onClick()},
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = emoji,
                fontSize = 26.sp
            )
            Column {
                Text(
                    text = baslik,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF25212D)
                )
                Text(
                    text = aciklama,
                    fontSize = 11.sp,
                    color = Color.Gray
                )
            }
        }
    }

}
@Composable
fun ToplulukEkrani(
    onGeriTikla: () -> Unit
){
    var gonderiler by remember {
        mutableStateOf(
            listOf(
                Triple(
                    "Ahmet Yılmaz",
                    "Bilgisayar Programcılığı",
                    "Arkadaşlar, programlama dersi için çalışma grubu kurmak isteyen var mı?",
                ),
                Triple(
                    "Zeynep Demir",
                    "Bilgisayar Programcılığı ",
                    "Bugün Laboratuvar dersinin notlarını paylaşabilecek var mı?"
                ),
                Triple(
                    "Mehmet Kaya",
                    "İşletme",
                    "Kampüste bugün etkinlik var mı ? Katılmak isteyenler yazabilir."
                )
            )
        )
    }
                var begeniler by remember {
                    mutableStateOf(setOf<Int>())
            }
                var gonderiMetni by remember {
                    mutableStateOf("")
                }
                var gonderiEklemeAcik by remember {mutableStateOf(false)}
                var yorumlar by remember {
                    mutableStateOf(
                        mapOf<Triple<String, String, String>, List<String>>()
                    )
                }

                var yorumAcikGonderi by remember {
                    mutableStateOf<Triple<String, String, String>?>(null)
                }

                var yorumMetni by remember {
                    mutableStateOf("")
                }
                var seciliGonderi by remember {
                    mutableStateOf<Triple<String, String, String>?>(null)
                }
                var silinecekGonderi by remember {
                    mutableStateOf<Triple<String, String, String>?>(null)
                }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF8F7FA))
                    .padding(16.dp)
            ) {
                if (seciliGonderi == null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onGeriTikla
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Geri",
                            tint = Color(0xFF5535A5)
                        )
                    }

                    Column (
                        modifier = Modifier.padding(16.dp)
                    ){
                        Text(
                            text = "Kampüs Topluluğu",
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF25212D)
                        )

                        Text(
                            text = "Üniversitenin sosyal yaşamı",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                gonderiEklemeAcik = true
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "✏️",
                            fontSize = 23.sp
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        Text(
                            text = "Aklından ne geçiyor?",
                            color = Color.Gray,
                            modifier = Modifier.weight(1f)
                        )

                        Icon(
                            imageVector = Icons.Default.AddCircle,
                            contentDescription = "Gönderi oluştur",
                            tint = Color(0xFF7653C5),
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Son Paylaşımlar",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF25212D)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    gonderiler.forEachIndexed { index, gonderi ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable{
                                    seciliGonderi = gonderi
                                },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(3.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                val kendiGonderisi = gonderi.first == "Kuzey Kuruluş"

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "👤  ${gonderi.first}",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.weight(1f))

                                    if (kendiGonderisi) {
                                        var menuAcik by remember { mutableStateOf(false) }

                                        Box {
                                            IconButton(
                                                onClick = { menuAcik = true }
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.MoreVert,
                                                    contentDescription = "Gönderi seçenekleri",
                                                    tint = Color.Gray
                                                )
                                            }

                                            DropdownMenu(
                                                expanded = menuAcik,
                                                onDismissRequest = { menuAcik = false }
                                            ) {
                                                DropdownMenuItem(
                                                    text = { Text("Gönderiyi sil") },
                                                    onClick = {
                                                        menuAcik = false
                                                        silinecekGonderi = gonderi
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = gonderi.second,
                                    fontSize = 12.sp,
                                    color = Color(0xFF7653C5)
                                )

                                Spacer(modifier = Modifier.height(14.dp))

                                Text(
                                    text = gonderi.third,
                                    fontSize = 15.sp,
                                    lineHeight = 23.sp,
                                    color = Color(0xFF33303A)
                                )

                                Spacer(modifier = Modifier.height(15.dp))

                                Divider(
                                    color = Color(0xFFEAE6F0),
                                    thickness = 1.dp
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    TextButton(
                                        onClick = {
                                            begeniler = if (index in begeniler) {
                                                begeniler - index
                                            } else {
                                                begeniler + index
                                            }
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (index in begeniler) {
                                                Icons.Default.Favorite
                                            } else {
                                                Icons.Default.FavoriteBorder
                                            },
                                            contentDescription = "Beğen",
                                            tint = if (index in begeniler) {
                                                Color.Red
                                            } else {
                                                Color.Gray
                                            }
                                        )

                                        Spacer(modifier = Modifier.width(6.dp))

                                        Text(
                                            text = if (index in begeniler) {
                                                "Beğenildi"
                                            } else {
                                                "Beğen"
                                            },
                                            color = Color.Gray
                                        )
                                    }

                                    Spacer(modifier = Modifier.weight(1f))

                                    TextButton(
                                        onClick = {
                                            yorumAcikGonderi = gonderi
                                        }
                                    ) {
                                        Text(
                                            text = "💬 Yorum yap (${yorumlar[gonderi]?.size ?: 0})",
                                            color = Color.Gray,
                                            fontSize = 13.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                } else {
                    seciliGonderi?.let { secili ->
                        GonderiDetayEkrani(
                            gonderi = secili,
                            yorumlar = yorumlar[secili].orEmpty(),
                            onGeriTikla = {
                                seciliGonderi = null
                            },
                            onYorumGonder = { yeniYorum ->
                                yorumlar = yorumlar + (
                                        secili to (yorumlar[secili].orEmpty() + yeniYorum)
                                        )
                            },
                            begendiMi = gonderiler.indexOf(secili) in begeniler,
                            onBegeniTikla = {
                                val index = gonderiler.indexOf(secili)

                                begeniler = if (index in begeniler) {
                                    begeniler - index
                                } else {
                                    begeniler + index
                                }
                            }
                        )
                    }
                }
            }

    if (gonderiEklemeAcik) {

        AlertDialog(
            onDismissRequest = {
                gonderiEklemeAcik = false
                gonderiMetni = ""
            },
            title = {
                Text("Yeni Gönderi")
            },
            text = {
                OutlinedTextField(
                    value = gonderiMetni,
                    onValueChange = {
                        gonderiMetni = it
                    },
                    placeholder = {
                        Text("Ne paylaşmak istiyorsun?")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (gonderiMetni.isNotBlank()) {
                            gonderiler = listOf(
                                Triple(
                                    "Kuzey Kuruluş",
                                    "Bilgisayar Programcılığı",
                                    gonderiMetni.trim()
                                )
                            ) + gonderiler

                            gonderiMetni = ""
                            gonderiEklemeAcik = false
                        }
                    }
                ) {
                    Text("Paylaş")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        gonderiEklemeAcik = false
                        gonderiMetni = ""
                    }
                ) {
                    Text("Vazgeç")
                }
            }
        )
    }
        if (yorumAcikGonderi != null) {

            AlertDialog(
                onDismissRequest = {
                    yorumAcikGonderi = null
                    yorumMetni = ""
                },
                title = {
                    Text("Yorumlar")
                },
                text = {
                    Column {
                        val mevcutYorumlar =
                            yorumlar[yorumAcikGonderi].orEmpty()

                        if (mevcutYorumlar.isEmpty()) {
                            Text(
                                text = "Henüz yorum yapılmamış.",
                                color = Color.Gray
                            )
                        } else {
                            mevcutYorumlar.forEach { yorum ->
                                Text(
                                    text = "👤 Kuzey Kuruluş",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = yorum,
                                    modifier = Modifier.padding(
                                        bottom = 12.dp
                                    )
                                )
                            }
                        }

                        OutlinedTextField(
                            value = yorumMetni,
                            onValueChange = {
                                yorumMetni = it
                            },
                            placeholder = {
                                Text("Yorumunu yaz...")
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            val seciliGonderi = yorumAcikGonderi

                            if (
                                seciliGonderi != null &&
                                yorumMetni.isNotBlank()
                            ) {
                                yorumlar = yorumlar + (
                                        seciliGonderi to (
                                                yorumlar[seciliGonderi].orEmpty() +
                                                        yorumMetni.trim()
                                                )
                                        )

                                yorumMetni = ""
                                yorumAcikGonderi = null
                            }
                        }
                    ) {
                        Text("Gönder")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            yorumAcikGonderi = null
                            yorumMetni = ""
                        }
                    ) {
                        Text("Vazgeç")
                    }
                }
            )
            if (silinecekGonderi != null) {
                AlertDialog(
                    onDismissRequest = {
                        silinecekGonderi = null
                    },
                    title = {
                        Text("Gönderiyi sil?")
                    },
                    text = {
                        Text("Bu gönderiyi silmek istediğine emin misin? Bu işlem geri alınamaz.")
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                val silinecek = silinecekGonderi

                                if (silinecek != null) {
                                    gonderiler = gonderiler - silinecek

                                    yorumlar = yorumlar - silinecek

                                    val silinenIndex = gonderiler.indexOf(silinecek)
                                    begeniler = begeniler - silinenIndex
                                }

                                silinecekGonderi = null
                            }
                        ) {
                            Text(
                                "Sil",
                                color = Color.Red
                            )
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                silinecekGonderi = null
                            }
                        ) {
                            Text("Vazgeç")
                        }
                    }
                )
            }
        }
    }
@Composable
fun GonderiDetayEkrani(
    gonderi: Triple<String, String, String>,
    yorumlar: List<String>,
    onGeriTikla: () -> Unit,
    onYorumGonder: (String) -> Unit,
    begendiMi: Boolean,
    onBegeniTikla: () -> Unit
) {
    var yorumMetni by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FA))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onGeriTikla) {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.ArrowBack,
                    contentDescription = "Geri",
                    tint = Color(0xFF5535A5)
                )
            }

            Text(
                text = "Gönderi Detayı",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "👤  ${gonderi.first}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )

                Text(
                    text = gonderi.second,
                    color = Color.Gray,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = gonderi.third,
                    fontSize = 16.sp,
                    color = Color(0xFF25212D)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Divider(color = Color(0xFFEAE7EF))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onBegeniTikla) {
                        Icon(
                            imageVector = if (begendiMi) {
                                Icons.Default.Favorite
                            } else {
                                Icons.Default.FavoriteBorder
                            },
                            contentDescription = "Beğen",
                            tint = Color(0xFFE53955)
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text(
                            text = if (begendiMi) "Beğenildi" else "Beğen",
                            color = Color(0xFFE53955)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.ChatBubbleOutline,
                            contentDescription = "Yorumlar",
                            tint = Color.Gray
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text(
                            text = "${yorumlar.size} yorum",
                            color = Color.Gray
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(1.dp))

        Text(
            text = "Yorumlar",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (yorumlar.isEmpty()) {
                Text(
                    text = "Henüz yorum yapılmamış. İlk yorumu sen yap!",
                    color = Color.Gray
                )
            } else {
                yorumlar.forEach { yorum ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Text(
                                text = "👤 Kuzey Kuruluş",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(text = yorum)
                        }
                    }
                }
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = yorumMetni,
                onValueChange = { yorumMetni = it },
                placeholder = {
                    Text("Yorumunu yaz...")
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                maxLines = 3
            )

            IconButton(
                onClick = {
                    if (yorumMetni.isNotBlank()) {
                        onYorumGonder(yorumMetni.trim())
                        yorumMetni = ""
                    }
                }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.Send,
                    contentDescription = "Yorum gönder",
                    tint = Color(0xFF5535A5)
                )
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GonderiDetayPreview(

) {
    BŞEÜ_KampüsTheme() {
        GonderiDetayEkrani(
            gonderi = Triple(
                "Ahmet Yılmaz",
                "Bilgisayar Programcılığı",
                "Arkadaşlar, programlama dersi için çalışma grubu kurmak isteyen var mı?"
            ),
            yorumlar = listOf(
                "Ben de katılabilirim!",
                "Bence çok iyi fikir."
            ),
            onGeriTikla = {},
            onYorumGonder = {},
            begendiMi = true,
            onBegeniTikla = {}
        )
    }
}
@Composable
fun HosgeldinEkrani(
    onGirisTikla: () -> Unit,
    onKayitTikla: () -> Unit,
    ) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF8F7FA))
            .safeDrawingPadding(),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp)
                .padding(24.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.okullogo),
                    contentDescription = "BŞEÜ Üniversite logosu",
                    modifier = Modifier.size(300.dp),
                    contentScale = ContentScale.Fit
                )

                Text(
                    text = "BŞEÜ",
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF5535A5)
                )

                Text(
                    text = "KAMPÜS",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold

                )

                Text(
                    text = "Üniversite hayatın artık cebinde!"
                )

                Button(
                    onClick = onGirisTikla,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp),
                    shape = RoundedCornerShape(14.dp)
                ){
                    Text("Giriş Yap")
                }

                OutlinedButton(
                    onClick = onKayitTikla,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 52.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Kayit Ol")
                }
            }
        }
    }

}

@Composable
fun GirisEkrani(
    onGeriTikla: () -> Unit,
    onGirisBasarili: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var sifre by remember { mutableStateOf("") }
    var hata by remember { mutableStateOf("") }
    var sifregorunur by remember {
        mutableStateOf(false)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FA))
            .safeDrawingPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 420.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TextButton(
                    onClick = onGeriTikla,
                    modifier = Modifier.fillMaxWidth()
                ){
                    Text("← Geri Dön")
                }
                Text(
                    text = "BŞEÜ Kampüs",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Hesabınıza giriş yapın",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(4.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        if (hata.isNotEmpty()) hata = ""
                    },
                    label = { Text("E-posta") },
                    placeholder = { Text("ornek@bilecik.edu.tr") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = sifre,
                    onValueChange = {
                        sifre = it
                        if (hata.isNotEmpty()) hata = ""
                    },
                    label = { Text("Şifre") },
                    singleLine = true,
                    visualTransformation = if (sifregorunur)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(
                            onClick = {
                                sifregorunur = !sifregorunur
                            }
                        ) {
                            Icon(
                                imageVector = if (sifregorunur)
                                    Icons.Filled.Visibility
                                else
                                    Icons.Filled.VisibilityOff,
                                contentDescription = "Şifreyi göster veya gizle"
                            )
                        }
                    },

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    ),
                    modifier = Modifier.fillMaxWidth()

                )

                if (hata.isNotEmpty()) {
                    Text(
                        text = hata,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Button(
                    onClick = {
                        hata = when {
                            email.isBlank() || sifre.isBlank() -> "Lütfen e-posta ve şifrenizi girin."
                            !email.contains("@") -> "Geçerli bir e-posta adresi girin."
                            else -> {
                                onGirisBasarili()
                                ""
                            }
                        }
                    },
                    modifier = Modifier
                        .widthIn(max = 320.dp)
                        .fillMaxWidth()
                        .heightIn(min = 50.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Giriş Yap")
                }
            }
        }
    }
}

@Composable
fun KayitEkrani(onGeriTikla: () -> Unit){

    var adSoyad by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var sifre by remember { mutableStateOf("") }
    var sifreTekrar by remember { mutableStateOf("") }
    var hata by remember {mutableStateOf("")}
    var sifreGorunur by remember { mutableStateOf(false) }
    var sifreTekrarGorunur by remember {mutableStateOf(false)}

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F7FA))
            .safeDrawingPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ){
        Card(
            modifier = Modifier
                .widthIn(max = 420.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TextButton(
                    onClick = onGeriTikla,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("← Geri Dön")
                }

                Text(
                    text = "BŞEÜ Kampüs",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Aramıza Katıl!",
                    style = MaterialTheme.typography.bodyMedium
                )

                OutlinedTextField(
                    value = adSoyad,
                    onValueChange = {adSoyad = it},
                    label = { Text("Ad Soyad")},
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it},
                    label = { Text("Üniversite E-postası")},
                    placeholder = { Text("ornek@bilecik.edu.tr")},
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = sifre,
                    onValueChange = {sifre = it},
                    label = { Text("Şifre")},
                    singleLine = true,
                    visualTransformation = if (sifreGorunur)
                        VisualTransformation.None
                                else
                        PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(
                            onClick = {
                                sifreGorunur = !sifreGorunur
                            }
                        ) {
                            Icon(
                                imageVector = if (sifreGorunur)
                                    Icons.Filled.Visibility
                                else
                                    Icons.Filled.VisibilityOff,
                                contentDescription = "Şifreyi Göster veya Gizle"
                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = sifreTekrar,
                    onValueChange =  {sifreTekrar = it },
                    label = { Text("Şifre Tekrar")},
                    singleLine = true,
                    visualTransformation = if (sifreTekrarGorunur)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),

                    trailingIcon = {
                        IconButton(
                            onClick = {
                                sifreTekrarGorunur = !sifreTekrarGorunur
                            }
                        ) {
                            Icon(
                                imageVector = if (sifreTekrarGorunur)
                                    Icons.Filled.Visibility
                                else
                                    Icons.Filled.VisibilityOff,
                                contentDescription = "Şifre tekrarını göster veya gizle"
                            )
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                if (hata.isNotEmpty()) {
                    Text(
                        text = hata,
                        color = Color.Red,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Button(
                    onClick = {
                        hata = when {
                            adSoyad.isBlank() ->
                                "Ad Soyad alanını doldurun."

                            email.isBlank() ->
                                "E-posta adresinizi girin."

                            !email.endsWith("@bilecik.edu.tr") ->
                                "Üniversite e-posta adresi kullanın."

                            sifre.length< 6 ->
                                "Şifre en az 6 karakter olmalı."

                            sifre != sifreTekrar ->
                                "şifreler birbirleriyle eşleşmiyor."

                            else -> ""
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 50.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Hesap Oluştur")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GirisEkraniPreview() {
    BŞEÜ_KampüsTheme {
        UygulamaAkisi()
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ToplulukEkraniPreview() {
    BŞEÜ_KampüsTheme {
        ToplulukEkrani(
            onGeriTikla = {}
        )
    }
}
