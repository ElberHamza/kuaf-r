
// API ADRESLERİ
const API_URL = "http://localhost:8081/api/services";
const EMPLOYEE_API = "http://localhost:8081/api/employees";

// GENEL DEĞİŞKENLER
let employees = [];
let currentIndex = 0;

const teamContainer = document.getElementById("team-container");
const teamModal = document.getElementById("team-modal");

// =====================================================
// HİZMETLERİ YÜKLE
// =====================================================

async function loadServices() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Hizmetler alınamadı! HTTP: " + response.status);
        }

        const services = await response.json();

        const serviceList = document.getElementById("service-list");

        if (!serviceList) {
            console.error("service-list elementi bulunamadı.");
            return;
        }

        serviceList.innerHTML = "";

        services.forEach(service => {
            const card = document.createElement("div");
            card.className = "service-card";

            const name = document.createElement("h3");
            name.textContent = service.name;

            const description = document.createElement("p");
            description.textContent = service.description ?? "";

            const price = document.createElement("h4");
            price.textContent = `${service.price} TL`;

            const duration = document.createElement("span");
            duration.textContent = `${service.duration} dakika`;

            card.append(name, description, price, duration);
            serviceList.appendChild(card);
        });

    } catch (error) {
        console.error("Hizmet hatası:", error);

        const serviceList = document.getElementById("service-list");

        if (serviceList) {
            serviceList.textContent =
                "Hizmetler yüklenirken bir hata oluştu.";
        }
    }
}

// =====================================================
// MOBİL MENÜ
// =====================================================

const menuToggle = document.getElementById("menu-toggle");
const navMenu = document.getElementById("nav-menu");

if (menuToggle && navMenu) {
    menuToggle.addEventListener("click", () => {
        navMenu.classList.toggle("active");
    });

    document.querySelectorAll("#nav-menu a").forEach(link => {
        link.addEventListener("click", () => {
            navMenu.classList.remove("active");
        });
    });
}

// =====================================================
// ÇALIŞANLARI API'DEN YÜKLE
// =====================================================

async function loadEmployees() {
    const loading = document.getElementById("team-loading");

    try {
        console.log("Çalışanlar yükleniyor...");

        const response = await fetch(`${EMPLOYEE_API}/active`);

        console.log("API yanıtı:", response.status);

        if (!response.ok) {
            throw new Error("API hatası: " + response.status);
        }

        employees = await response.json();

        console.log("API'den gelen çalışan sayısı:", employees.length);
        console.log("Gelen çalışanlar:", employees);

        renderEmployees();

        if (loading) {
            loading.style.display = "none";
        }

    } catch (error) {
        console.error("Çalışanlar yüklenirken hata:", error);

        if (loading) {
            loading.textContent =
                "Çalışanlar yüklenemedi. Lütfen tekrar deneyin.";
        }
    }
}

// =====================================================
// ÇALIŞAN KARTLARINI OLUŞTUR
// =====================================================


function renderEmployees() {

    if (!teamContainer) {
        console.error("team-container elementi bulunamadı.");
        return;
    }

    teamContainer.innerHTML = "";

    if (!employees || employees.length === 0) {
        teamContainer.textContent = "Henüz çalışan eklenmemiş.";
        return;
    }

    employees.forEach(employee => {

        const card = document.createElement("div");
        card.className = "team-card";

        // ÇALIŞAN FOTOĞRAFI
        const image = document.createElement("img");

        image.src = employee.imageUrl || "images/default-user.png";
        image.alt = employee.name || "Çalışan";

        image.onerror = function () {
            this.onerror = null;
            this.src = "images/default-user.png";
        };

        // ÇALIŞAN ADI
        const name = document.createElement("h3");
        name.textContent = employee.name || "";

        // ÇALIŞAN GÖREVİ
        const role = document.createElement("p");
        role.textContent = employee.role || "";

        // PROFİL BUTONU
        const more = document.createElement("span");
        more.className = "team-more";
        more.textContent = "Profili İncele →";

        card.append(image, name, role, more);

        // DETAY PENCERESİNİ AÇ
        card.addEventListener("click", () => {
            openEmployeeModal(employee);
        });

        teamContainer.appendChild(card);

    });

    currentIndex = 0;

}


// =====================================================
// ÇALIŞAN DETAY PENCERESİ
// =====================================================

function openEmployeeModal(employee) {

    if (!teamModal) {
        console.error("team-modal elementi bulunamadı.");
        return;
    }

    document.getElementById("team-name").textContent =
        employee.name || "";

    document.getElementById("team-role").textContent =
        employee.role || "";

    document.getElementById("team-description").textContent =
        employee.description || employee.specialty || "";

    const modalImage = document.getElementById("team-modal-image");

    modalImage.src = employee.imageUrl || "images/default-user.png";
    modalImage.alt = employee.name || "Çalışan";

    modalImage.onerror = function () {
        this.onerror = null;
        this.src = "images/default-user.png";
    };

    teamModal.classList.add("active");
}

// =====================================================
// DETAY PENCERESİNİ KAPAT
// =====================================================

const closeTeam = document.getElementById("close-team");

if (closeTeam && teamModal) {
    closeTeam.addEventListener("click", () => {
        teamModal.classList.remove("active");
    });

    teamModal.addEventListener("click", event => {
        if (event.target === teamModal) {
            teamModal.classList.remove("active");
        }
    });
}


// =====================================================
// EKİP KAYDIRMA SİSTEMİ - ANİMASYONLU SONSUZ DÖNGÜ
// =====================================================

let isAnimating = false;

const animationDuration = 500;

// Bir kartın genişliği + kartlar arasındaki boşluk
function getCardStep() {
    const firstCard = teamContainer.querySelector(".team-card");

    if (!firstCard) return 0;

    const cardWidth = firstCard.getBoundingClientRect().width;
    const styles = window.getComputedStyle(teamContainer);
    const gap = parseFloat(styles.columnGap) || 0;

    return cardWidth + gap;
}

// Animasyon tamamlandığında çalışır
function finishCarouselAnimation() {
    teamContainer.style.transition = "none";
    teamContainer.style.transform = "translateX(0)";

    // Tarayıcıya yeni konumu uygulat
    teamContainer.offsetWidth;

    teamContainer.style.transition = "";
    isAnimating = false;
}

// SOLA KAYDIR
function moveNext() {
    if (isAnimating || employees.length <= 1) return;

    const step = getCardStep();

    if (!step) return;

    isAnimating = true;

    teamContainer.style.transform = `translateX(-${step}px)`;

    teamContainer.addEventListener("transitionend", function handler(event) {
        if (event.target !== teamContainer ||
            event.propertyName !== "transform") return;

        teamContainer.removeEventListener("transitionend", handler);

        // En soldaki çalışanı en sağa taşı
        teamContainer.appendChild(teamContainer.firstElementChild);

        finishCarouselAnimation();

    });
}

// SAĞA KAYDIR
function movePrevious() {
    if (isAnimating || employees.length <= 1) return;

    const step = getCardStep();

    if (!step) return;

    isAnimating = true;

    // En sağdaki çalışanı en sola al
    teamContainer.insertBefore(
        teamContainer.lastElementChild,
        teamContainer.firstElementChild
    );

    // Önce kartları animasyonsuz şekilde başlangıç konumuna getir
    teamContainer.style.transition = "none";
    teamContainer.style.transform = `translateX(-${step}px)`;

    teamContainer.offsetWidth;

    // Ardından animasyonla normal konuma kaydır
    teamContainer.style.transition = "";
    requestAnimationFrame(() => {
        teamContainer.style.transform = "translateX(0)";
    });

    teamContainer.addEventListener("transitionend", function handler(event) {
        if (event.target !== teamContainer ||
            event.propertyName !== "transform") return;

        teamContainer.removeEventListener("transitionend", handler);

        finishCarouselAnimation();
    });
}

// SAĞ OK BUTONU
const nextButton = document.getElementById("team-next");

if (nextButton) {
    nextButton.addEventListener("click", moveNext);
}

// SOL OK BUTONU
const prevButton = document.getElementById("team-prev");

if (prevButton) {
    prevButton.addEventListener("click", movePrevious);
}

// Geçmiş tarihlerden randevu alınmasını engelle

// TARİH VE SAAT KONTROLÜ

const appointmentDateInput = document.getElementById("appointmentDate");
const appointmentTimeInput = document.getElementById("startTime");

function updateAppointmentLimits() {

    if (!appointmentDateInput || !appointmentTimeInput) return;

    const now = new Date();

    const year = now.getFullYear();
    const month = String(now.getMonth() + 1).padStart(2, "0");
    const day = String(now.getDate()).padStart(2, "0");

    const today = `${year}-${month}-${day}`;

    // Geçmiş tarihleri engelle
    appointmentDateInput.min = today;

    // Tarih seçildiğinde saat kontrolü
    if (appointmentDateInput.value === today) {

        const hours = String(now.getHours()).padStart(2, "0");
        const minutes = String(now.getMinutes()).padStart(2, "0");

        appointmentTimeInput.min = `${hours}:${minutes}`;

    } else {

        // Gelecek günlerde geçmiş saat kısıtlaması yok
        appointmentTimeInput.min = "09:00";

    }

}

appointmentDateInput.addEventListener("change", updateAppointmentLimits);

updateAppointmentLimits();



async function loadAppointmentEmployees() {

    const employeeSelect = document.getElementById("employeeId");

    if (!employeeSelect) return;

    try {

        const response = await fetch("http://localhost:8081/api/employees");

        if (!response.ok) {
            throw new Error("Çalışanlar getirilemedi.");
        }

        const employeesData = await response.json();

        employeeSelect.innerHTML =
            '<option value="">Çalışan seçiniz</option>';

        employeesData.forEach(employee => {

            const option = document.createElement("option");

            option.value = employee.id;
            option.textContent = employee.name;

            employeeSelect.appendChild(option);

        });

    } catch (error) {

        console.error("Randevu çalışanları yüklenemedi:", error);

        employeeSelect.innerHTML =
            '<option value="">Çalışanlar yüklenemedi</option>';

    }
}

// RANDEVU FORMUNA HİZMETLERİ GETİR

async function loadAppointmentServices() {

    const serviceSelect = document.getElementById("serviceId");

    if (!serviceSelect) return;

    try {

        const response = await fetch("http://localhost:8081/api/services");

        if (!response.ok) {
            throw new Error("Hizmetler getirilemedi.");
        }

        const services = await response.json();

        serviceSelect.innerHTML =
            '<option value="">Hizmet seçiniz</option>';

        services.forEach(service => {

            const option = document.createElement("option");

            option.value = service.id;

            option.textContent =
                `${service.name} - ${service.price} TL`;

            serviceSelect.appendChild(option);

        });

    } catch (error) {

        console.error("Randevu hizmetleri yüklenemedi:", error);

        serviceSelect.innerHTML =
            '<option value="">Hizmetler yüklenemedi</option>';

    }
}

// İSİM ALANINDA SAYI GİRİŞİNİ ENGELLE

const customerNameInput = document.getElementById("customerName");

if (customerNameInput) {

    customerNameInput.addEventListener("input", function () {

        this.value = this.value.replace(/[0-9]/g, "");

    });

}


// TELEFON ALANINDA HARF GİRİŞİNİ ENGELLE


const customerPhoneInput = document.getElementById("customerPhone");

if (customerPhoneInput) {

    customerPhoneInput.addEventListener("input", function () {

        // Sadece rakam kabul et
        this.value = this.value.replace(/\D/g, "").slice(0, 11);

        // 05 ile başlamasını kontrol et
        if (this.value.length >= 2 && !this.value.startsWith("05")) {
            this.setCustomValidity("Telefon numarası 05 ile başlamalıdır.");
        } else if (this.value.length > 0 && this.value.length < 11) {
            this.setCustomValidity("Telefon numarası 11 haneli olmalıdır.");
        } else {
            this.setCustomValidity("");
        }

    });

    customerPhoneInput.addEventListener("invalid", function () {

        if (!this.value) {
            this.setCustomValidity("Telefon numarası zorunludur.");
        } else if (!this.value.startsWith("05")) {
            this.setCustomValidity("Telefon numarası 05 ile başlamalıdır.");
        } else {
            this.setCustomValidity("Telefon numarası 11 haneli olmalıdır.");
        }

    });

}

// RANDEVU OLUŞTURMA

const appointmentForm = document.getElementById("appointmentForm");

if (appointmentForm) {

    appointmentForm.addEventListener("submit", async function (event) {

        event.preventDefault();

        const customerName = document.getElementById("customerName").value.trim();
        const customerPhone = document.getElementById("customerPhone").value.trim();
        const serviceId = document.getElementById("serviceId").value;
        const employeeId = document.getElementById("employeeId").value;
        const appointmentDate = document.getElementById("appointmentDate").value;
        const startTime = document.getElementById("startTime").value;

        const message = document.getElementById("appointmentMessage");
        const submitButton = appointmentForm.querySelector('button[type="submit"]');

        // Telefon kontrolü
        if (!/^05\d{9}$/.test(customerPhone)) {
            message.textContent = "Telefon numarası 05 ile başlamalı ve 11 haneli olmalıdır.";
            message.style.color = "red";
            return;
        }

        // İsim kontrolü
        if (/\d/.test(customerName)) {
            message.textContent = "İsim alanında sayı kullanamazsınız.";
            message.style.color = "red";
            return;
        }

        // Boş alan kontrolü
        if (!serviceId || !employeeId || !appointmentDate || !startTime) {
            message.textContent = "Lütfen bütün alanları doldurun.";
            message.style.color = "red";
            return;
        }

        // Geçmiş tarih ve saat kontrolü
        const selectedDateTime = new Date(`${appointmentDate}T${startTime}:00`);

        if (selectedDateTime <= new Date()) {
            message.textContent = "Geçmiş tarih veya saat için randevu alamazsınız.";
            message.style.color = "red";
            return;
        }

        // Çalışma saati kontrolü
        if (startTime < "09:00" || startTime >= "20:00") {
            message.textContent = "Randevu saati 09:00 ile 20:00 arasında olmalıdır.";
            message.style.color = "red";
            return;
        }

        // API'ye gönderilecek veriler
        const appointmentData = {
            customerName: customerName,
            customerPhone: customerPhone,
            serviceId: serviceId,
            employeeId: employeeId,
            appointmentDate: appointmentDate,
            startTime: startTime
        };

        try {

            submitButton.disabled = true;
            submitButton.textContent = "Randevu oluşturuluyor...";

            const response = await fetch("http://localhost:8081/api/appointments", {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(appointmentData)

            });

            const result = await response.text();

            if (!response.ok) {
                throw new Error(result || "Randevu oluşturulamadı.");
            }

            message.textContent = "Randevunuz başarıyla oluşturuldu!";
            message.style.color = "green";

            appointmentForm.reset();

            // Form seçeneklerini tekrar yükle
            loadAppointmentServices();
            loadAppointmentEmployees();

        } catch (error) {

            console.error("Randevu oluşturma hatası:", error);

            message.textContent = error.message || "Bir hata oluştu.";
            message.style.color = "red";

        } finally {

            submitButton.disabled = false;
            submitButton.textContent = "Randevu Oluştur";

        }

    });

}




loadAppointmentServices();


loadAppointmentEmployees();


// =====================================================
// UYGULAMAYI BAŞLAT
// =====================================================

loadServices();
loadEmployees();
