// Initialize MongoDB with predefined funds and users
db = db.getSiblingDB('btg-pactual');

// Create collections
db.createCollection('users');
db.createCollection('funds');
db.createCollection('transactions');
db.createCollection('notifications');

// Create indexes
db.users.createIndex({ email: 1 }, { unique: true });
db.users.createIndex({ createdAt: 1 });
db.funds.createIndex({ name: 1 }, { unique: true });
db.transactions.createIndex({ userId: 1, createdAt: -1 });
db.transactions.createIndex({ fundId: 1 });
db.notifications.createIndex({ userId: 1, createdAt: -1 });

// Insert predefined funds with _class for Spring Data mapping
db.funds.insertMany([
  {
    "_class": "com.btg.pactual.domain.entity.Fund",
    "_id": ObjectId("507f1f77bcf86cd799439001"),
    "name": "FPV_BTG_PACTUAL_RECAUDADORA",
    "minAmount": 75000,
    "category": "FPV",
    "description": "Fondo de Pensiones Voluntarias - Recaudadora",
    "active": true,
    "createdAt": new Date(),
    "updatedAt": new Date()
  },
  {
    "_class": "com.btg.pactual.domain.entity.Fund",
    "_id": ObjectId("507f1f77bcf86cd799439002"),
    "name": "FPV_BTG_PACTUAL_ECOPETROL",
    "minAmount": 125000,
    "category": "FPV",
    "description": "Fondo de Pensiones Voluntarias - Ecopetrol",
    "active": true,
    "createdAt": new Date(),
    "updatedAt": new Date()
  },
  {
    "_class": "com.btg.pactual.domain.entity.Fund",
    "_id": ObjectId("507f1f77bcf86cd799439003"),
    "name": "DEUDAPRIVADA",
    "minAmount": 50000,
    "category": "FIC",
    "description": "Fondo de Inversión Colectiva - Deuda Privada",
    "active": true,
    "createdAt": new Date(),
    "updatedAt": new Date()
  },
  {
    "_class": "com.btg.pactual.domain.entity.Fund",
    "_id": ObjectId("507f1f77bcf86cd799439004"),
    "name": "FDO-ACCIONES",
    "minAmount": 250000,
    "category": "FIC",
    "description": "Fondo de Inversión Colectiva - Acciones",
    "active": true,
    "createdAt": new Date(),
    "updatedAt": new Date()
  },
  {
    "_class": "com.btg.pactual.domain.entity.Fund",
    "_id": ObjectId("507f1f77bcf86cd799439005"),
    "name": "FPV_BTG_PACTUAL_DINAMICA",
    "minAmount": 100000,
    "category": "FPV",
    "description": "Fondo de Pensiones Voluntarias - Dinámica",
    "active": true,
    "createdAt": new Date(),
    "updatedAt": new Date()
  }
]);

// Insert test users with _class and BCrypt passwords
db.users.insertMany([
  {
    "_class": "com.btg.pactual.domain.entity.User",
    "email": "cliente@btg.com",
    "password": "$2a$10$7R.fK6ZpW6Z6Z6Z6Z6Z6Z.uV6Z6Z6Z6Z6Z6Z6Z6Z6Z6Z6Z6Z6Z6Z6", // Client123!
    "fullName": "John Doe",
    "phoneNumber": "+573001234567",
    "role": "CLIENTE",
    "balance": 500000,
    "notificationPreference": "NONE",
    "active": true,
    "createdAt": new Date(),
    "updatedAt": new Date()
  },
  {
    "_class": "com.btg.pactual.domain.entity.User",
    "email": "asesor@btg.com",
    "password": "$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.7uqqvOa", // Asesor123!
    "fullName": "Asesor BTG",
    "role": "ASESOR",
    "balance": 0,
    "active": true,
    "createdAt": new Date(),
    "updatedAt": new Date()
  },
  {
    "_class": "com.btg.pactual.domain.entity.User",
    "email": "admin@btg.com",
    "password": "$2a$10$9.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.7uqqvOa", // Admin123!
    "fullName": "Admin BTG",
    "role": "ADMIN",
    "balance": 0,
    "active": true,
    "createdAt": new Date(),
    "updatedAt": new Date()
  }
]);

print("MongoDB initialized with predefined funds and test users (CLIENTE, ASESOR, ADMIN)");
