# Roles and Permissions

## 📋 Roles

| ID | Role Name | Role Code | Description | Status |
|----|-----------|------------|-------------|--------|
| 1 | Admin | ROLE_ADMIN | System administrator with all permissions | ✅ Enabled |
| 2 | Manager | ROLE_MANAGER | Store manager, manages staff and orders | ✅ Enabled |
| 3 | Staff | ROLE_STAFF | Regular staff, daily operations | ✅ Enabled |

---

## 🔐 Permission Tree Structure

### Level 1 Menus (10)

| ID | Permission Name | Permission Code | Type | Route Path |
|----|-----------------|-----------------|------|------------|
| 1 | User Management | user | Menu | /user |
| 7 | Operation Log | log | Menu | /log |
| 9 | Product Management | product | Menu | /product |
| 15 | Category | category | Menu | /category |
| 20 | Specification | spec | Menu | /spec |
| 25 | Stock Management | stock | Menu | /stock |
| 28 | Member Management | member | Menu | /member |
| 33 | Member Tag | tag | Menu | /tag |
| 38 | Message Management | message | Menu | /message |
| 41 | Message Template | template | Menu | /template |

---

### Permission Details

#### 1️⃣ User Management (user) - ID:1

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 2 | View Users | user:list | Button | View user list |
| 3 | Add User | user:add | Button | Create new user |
| 4 | Edit User | user:edit | Button | Edit user info |
| 5 | Delete User | user:delete | Button | Delete user |
| 6 | Reset Password | user:resetPwd | Button | Reset user password |

#### 2️⃣ Operation Log (log) - ID:7

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 8 | View Log | log:list | Button | View operation logs |

#### 3️⃣ Product Management (product) - ID:9

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 10 | View Products | product:list | Button | View product list |
| 11 | Add Product | product:add | Button | Create new product |
| 12 | Edit Product | product:edit | Button | Edit product info |
| 13 | Delete Product | product:delete | Button | Delete product |
| 14 | Publish/Unpublish | product:publish | Button | Product publish/unpublish |

#### 4️⃣ Category (category) - ID:15

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 16 | View Categories | category:list | Button | View category list |
| 17 | Add Category | category:add | Button | Create new category |
| 18 | Edit Category | category:edit | Button | Edit category |
| 19 | Delete Category | category:delete | Button | Delete category |

#### 5️⃣ Specification (spec) - ID:20

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 21 | View Specs | spec:list | Button | View specification list |
| 22 | Add Spec | spec:add | Button | Create new specification |
| 23 | Edit Spec | spec:edit | Button | Edit specification |
| 24 | Delete Spec | spec:delete | Button | Delete specification |

#### 6️⃣ Stock Management (stock) - ID:25

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 26 | View Stock | stock:list | Button | View stock |
| 27 | Adjust Stock | stock:adjust | Button | Adjust stock quantity |

#### 7️⃣ Member Management (member) - ID:28

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 29 | View Members | member:list | Button | View member list |
| 30 | Add Member | member:add | Button | Create new member |
| 31 | Edit Member | member:edit | Button | Edit member info |
| 32 | Delete Member | member:delete | Button | Delete member |

#### 8️⃣ Member Tag (tag) - ID:33

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 34 | View Tags | tag:list | Button | View tag list |
| 35 | Add Tag | tag:add | Button | Create new tag |
| 36 | Edit Tag | tag:edit | Button | Edit tag |
| 37 | Delete Tag | tag:delete | Button | Delete tag |

#### 9️⃣ Message Management (message) - ID:38

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 39 | View Messages | message:list | Button | View message list |
| 40 | Send Message | message:send | Button | Send message |

#### 🔟 Message Template (template) - ID:41

| ID | Permission Name | Permission Code | Type | Description |
|----|-----------------|-----------------|------|-------------|
| 42 | View Templates | template:list | Button | View template list |
| 43 | Add Template | template:add | Button | Create new template |
| 44 | Edit Template | template:edit | Button | Edit template |
| 45 | Delete Template | template:delete | Button | Delete template |

---

## 👥 Role-Permission Assignment

### Admin (ROLE_ADMIN) - ID:1
✅ **Has all 45 permissions**

| Module | Permissions |
|--------|-------------|
| User Management | ✅ All (View, Add, Edit, Delete, Reset Password) |
| Operation Log | ✅ View Log |
| Product Management | ✅ All |
| Category | ✅ All |
| Specification | ✅ All |
| Stock Management | ✅ All (View, Adjust) |
| Member Management | ✅ All |
| Member Tag | ✅ All |
| Message Management | ✅ All (View, Send) |
| Message Template | ✅ All |

---

### Manager (ROLE_MANAGER) - ID:2
✅ **Has 39 permissions** (No user management)

| Module | Permissions |
|--------|-------------|
| User Management | ❌ None |
| Operation Log | ✅ View Log |
| Product Management | ✅ All |
| Category | ✅ All |
| Specification | ✅ All |
| Stock Management | ✅ All (View, Adjust) |
| Member Management | ✅ All |
| Member Tag | ✅ All |
| Message Management | ✅ All |
| Message Template | ✅ All |

---

### Staff (ROLE_STAFF) - ID:3
✅ **Has 4 permissions** (Read-only + Publish/Unpublish)

| Module | Permissions |
|--------|-------------|
| User Management | ❌ None |
| Operation Log | ❌ None |
| Product Management | ✅ View Products, Publish/Unpublish |
| Category | ❌ None |
| Specification | ❌ None |
| Stock Management | ✅ View Stock |
| Member Management | ❌ None |
| Member Tag | ❌ None |
| Message Management | ✅ Send Message |
| Message Template | ❌ None |

---

## 📊 Permission Statistics Summary

| Role | Permission Count | Percentage |
|------|-----------------|------------|
| Admin | 45 | 100% |
| Manager | 39 | 87% |
| Staff | 4 | 9% |

---

## 📝 User-Role Assignment

| User ID | Username | Role |
|---------|----------|------|
| 1 | admin | Admin |
| 2 | manager | Manager |
| 3 | staff | Staff |
| 4 | test01 | Admin |
| 5 | test02 | Admin |

---

**Summary**:
- Roles: 3
- Permissions: 45 (10 menus + 35 buttons)
- Users: 5
