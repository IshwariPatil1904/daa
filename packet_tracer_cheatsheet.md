# Cisco Packet Tracer — Minimal Copy-Paste Cheat Sheet

> [!TIP]
> On any **Router CLI** first boot, if it prompts `Would you like to enter the initial configuration dialog? [yes/no]:`, type `no` and press **Enter** before pasting the block.  
> Press **Options → Preferences (`Ctrl+R`) → Always Show Port Labels in Logical Workspace** so port names (`Fa0/0`, `Se2/0`) stay visible.

---

## 1. Assignment 2A — Small Wired & Wireless LAN + Commands

### Build Steps
1. **Place devices:** `PC0`, `PC1`, `Laptop0`, `Laptop1`, `Switch0` (`2960`), `AccessPoint0` (`AP-PT`).
2. **Swap Wi-Fi cards on `Laptop0` & `Laptop1`:**
   - Click Laptop → **Physical** tab → click **Power button** (OFF) → drag wired NIC out to left list → drag **`WPC300N`** into slot → click **Power button** (ON).
3. **Wire (Copper Straight-Through):**
   - `PC0 (Fa0)` ↔ `Switch0 (Fa0/1)`
   - `PC1 (Fa0)` ↔ `Switch0 (Fa0/2)`
   - `AccessPoint0 (Port 0)` ↔ `Switch0 (Fa0/3)`
4. **PC/Laptop IPs** (**Desktop → IP Configuration → Static**, Mask `255.255.255.0`):

| Device | IPv4 Address | Subnet Mask |
| :--- | :--- | :--- |
| `PC0` | `192.168.1.1` | `255.255.255.0` |
| `PC1` | `192.168.1.2` | `255.255.255.0` |
| `Laptop0` | `192.168.1.3` | `255.255.255.0` |
| `Laptop1` | `192.168.1.4` | `255.255.255.0` |

### Terminal Commands (`PC0` → Desktop → Command Prompt)
```bat
ipconfig
ipconfig /all
ping 192.168.1.2
ping 192.168.1.3
ping 192.168.1.4
arp -a
tracert 192.168.1.3
netstat
```

**Run on real Windows CMD (for OS-only commands):**
```bat
nslookup www.google.com
route print
pathping 8.8.8.8
nbtstat -n
nmap 192.168.1.1
```

---

## 2. Assignment 2B — Switch (VLAN 10) & Router

### Build Steps
1. **Place devices:** `Router0` (`2911` or `1941`), `Switch0` (`2960`), `PC0`, `PC1`, `PC2`.
2. **Wire (Copper Straight-Through; Cross-Over or auto for `PC2 ↔ Router0`):**
   - `PC0 (Fa0)` ↔ `Switch0 (Fa0/1)`
   - `PC1 (Fa0)` ↔ `Switch0 (Fa0/2)`
   - `Switch0 (Gi0/1)` ↔ `Router0 (Gi0/0)`
   - `PC2 (Fa0)` ↔ `Router0 (Gi0/1)`

### `Switch0` CLI (Copy & Paste)
```ios
enable
configure terminal
hostname LabSwitch
enable secret cisco123
vlan 10
name Students
exit
interface fastEthernet 0/1
switchport mode access
switchport access vlan 10
exit
interface fastEthernet 0/2
switchport mode access
switchport access vlan 10
exit
interface gigabitEthernet 0/1
switchport mode access
switchport access vlan 10
end
show vlan brief
```

### `Router0` CLI (Copy & Paste)
```ios
enable
configure terminal
hostname LabRouter
interface gigabitEthernet 0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit
interface gigabitEthernet 0/1
ip address 192.168.2.1 255.255.255.0
no shutdown
end
show ip interface brief
```

### PC IPs (Mask `255.255.255.0`)
| Device | IPv4 Address | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- |
| `PC0` | `192.168.1.2` | `255.255.255.0` | `192.168.1.1` |
| `PC1` | `192.168.1.3` | `255.255.255.0` | `192.168.1.1` |
| `PC2` | `192.168.2.2` | `255.255.255.0` | `192.168.2.1` |

### Verify
```bat
:: On PC0 Command Prompt:
ping 192.168.1.3
ping 192.168.2.2
```
```ios
! On Switch0 CLI:
show vlan brief
show mac-address-table
```

---

## 3. Assignment 8 — Single-Area OSPFv2

### Build Steps
1. **Place devices:** 3 Routers (`Router0`, `Router1`, `Router2`), 3 Switches (`Switch0`–`Switch2`, `2960-24TT`), 6 PCs (`PC0`–`PC5`).
   - Make sure `Router0` & `Router2` have `Fa0/0`, `Fa0/1`, `Se0/0/0`, and `Router1` has `Fa0/0`, `Fa0/1`, `Fa1/0`.
2. **Wire:**
   - **LANs (Straight-Through):** `Router0(Fa0/0) ↔ Switch0 ↔ PC0, PC1` | `Router1(Fa0/0) ↔ Switch1 ↔ PC2, PC3` | `Router2(Fa0/0) ↔ Switch2 ↔ PC4, PC5`
   - **Router Ethernet Links:** `Router0(Fa0/1) ↔ Router1(Fa0/1)` | `Router1(Fa1/0) ↔ Router2(Fa0/1)`
   - **Serial Link:** `Router0(Se0/0/0) ↔ Router2(Se0/0/0)`

### PC IPs (Mask `255.255.255.0`)
| Devices | IPv4 Addresses | Default Gateway |
| :--- | :--- | :--- |
| `PC0`, `PC1` | `192.168.1.2`, `192.168.1.3` | `192.168.1.4` |
| `PC2`, `PC3` | `192.168.2.2`, `192.168.2.3` | `192.168.2.4` |
| `PC4`, `PC5` | `192.168.3.2`, `192.168.3.3` | `192.168.3.4` |

### `Router0` CLI
```ios
enable
configure terminal
hostname Router0
interface FastEthernet0/0
ip address 192.168.1.4 255.255.255.0
no shutdown
interface FastEthernet0/1
ip address 192.168.4.2 255.255.255.0
ip ospf cost 50
no shutdown
interface Serial0/0/0
ip address 192.168.6.2 255.255.255.0
ip ospf cost 150
no shutdown
router ospf 1
router-id 1.1.1.1
network 192.168.1.0 0.0.0.255 area 0
network 192.168.4.0 0.0.0.255 area 0
network 192.168.6.0 0.0.0.255 area 0
end
write memory
```

### `Router1` CLI
```ios
enable
configure terminal
hostname Router1
interface FastEthernet0/0
ip address 192.168.2.4 255.255.255.0
no shutdown
interface FastEthernet0/1
ip address 192.168.4.3 255.255.255.0
ip ospf cost 50
no shutdown
interface FastEthernet1/0
ip address 192.168.5.2 255.255.255.0
ip ospf cost 50
no shutdown
router ospf 1
router-id 2.2.2.2
network 192.168.2.0 0.0.0.255 area 0
network 192.168.4.0 0.0.0.255 area 0
network 192.168.5.0 0.0.0.255 area 0
end
write memory
```

### `Router2` CLI
```ios
enable
configure terminal
hostname Router2
interface FastEthernet0/0
ip address 192.168.3.4 255.255.255.0
no shutdown
interface FastEthernet0/1
ip address 192.168.5.3 255.255.255.0
ip ospf cost 50
no shutdown
interface Serial0/0/0
ip address 192.168.6.3 255.255.255.0
ip ospf cost 150
no shutdown
router ospf 1
router-id 3.3.3.3
network 192.168.3.0 0.0.0.255 area 0
network 192.168.5.0 0.0.0.255 area 0
network 192.168.6.0 0.0.0.255 area 0
end
write memory
```

### Verify (`Router0` CLI)
```ios
show ip ospf neighbor
show ip route
```
*(Should pick cost `100` path via `192.168.4.3` over direct Serial cost `150`.)*

---

## 4. Assignment 9 — RIPv2 (5-Router Diamond)

### Build Steps
1. **Place devices:** 5 `PT-Router` (`Router0`–`Router4`), 3 `2960-24TT` Switches (`Switch0`–`Switch2`), 6 PCs (`PC0`–`PC5`).
2. **Expand `Router2`:** Physical tab → Power OFF → add **`PT-ROUTER-NM-1CFE`** (adds `FastEthernet6/0`) → Power ON.
3. **Wire:**
   - **LANs (Straight-Through):**
     - `Router0 (Fa0/0)` ↔ `Switch0` ↔ `PC0`, `PC1`
     - `Router2 (Fa6/0)` ↔ `Switch1` ↔ `PC2`, `PC3`
     - `Router4 (Fa0/0)` ↔ `Switch2` ↔ `PC4`, `PC5`
   - **Top Path (Serial DCE — click first router first for clock):**
     - `Router0 (Se2/0)` ↔ `Router1 (Se2/0)`
     - `Router1 (Se3/0)` ↔ `Router4 (Se2/0)`
   - **Bottom Path (Copper Cross-Over):**
     - `Router0 (Fa1/0)` ↔ `Router2 (Fa0/0)`
     - `Router2 (Fa1/0)` ↔ `Router3 (Fa0/0)`
     - `Router3 (Fa1/0)` ↔ `Router4 (Fa1/0)`

### PC IPs (Mask `255.255.255.0`)
| Devices | IPv4 Addresses | Default Gateway |
| :--- | :--- | :--- |
| `PC0`, `PC1` | `192.168.1.2`, `192.168.1.3` | `192.168.1.1` |
| `PC2`, `PC3` | `192.168.2.2`, `192.168.2.3` | `192.168.2.1` |
| `PC4`, `PC5` | `192.168.3.2`, `192.168.3.3` | `192.168.3.1` |

### `Router0` CLI
```ios
enable
configure terminal
hostname Router0
interface FastEthernet0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
interface Serial2/0
ip address 192.168.10.1 255.255.255.0
clock rate 64000
no shutdown
interface FastEthernet1/0
ip address 192.168.30.1 255.255.255.0
no shutdown
router rip
version 2
no auto-summary
network 192.168.1.0
network 192.168.10.0
network 192.168.30.0
end
write memory
```

### `Router1` CLI
```ios
enable
configure terminal
hostname Router1
interface Serial2/0
ip address 192.168.10.2 255.255.255.0
no shutdown
interface Serial3/0
ip address 192.168.20.1 255.255.255.0
clock rate 64000
no shutdown
router rip
version 2
no auto-summary
network 192.168.10.0
network 192.168.20.0
end
write memory
```

### `Router2` CLI
```ios
enable
configure terminal
hostname Router2
interface FastEthernet0/0
ip address 192.168.30.2 255.255.255.0
no shutdown
interface FastEthernet1/0
ip address 192.168.40.1 255.255.255.0
no shutdown
interface FastEthernet6/0
ip address 192.168.2.1 255.255.255.0
no shutdown
router rip
version 2
no auto-summary
network 192.168.2.0
network 192.168.30.0
network 192.168.40.0
end
write memory
```

### `Router3` CLI
```ios
enable
configure terminal
hostname Router3
interface FastEthernet0/0
ip address 192.168.40.2 255.255.255.0
no shutdown
interface FastEthernet1/0
ip address 192.168.50.1 255.255.255.0
no shutdown
router rip
version 2
no auto-summary
network 192.168.40.0
network 192.168.50.0
end
write memory
```

### `Router4` CLI
```ios
enable
configure terminal
hostname Router4
interface FastEthernet0/0
ip address 192.168.3.1 255.255.255.0
no shutdown
interface Serial2/0
ip address 192.168.20.2 255.255.255.0
no shutdown
interface FastEthernet1/0
ip address 192.168.50.2 255.255.255.0
no shutdown
router rip
version 2
no auto-summary
network 192.168.3.0
network 192.168.20.0
network 192.168.50.0
end
write memory
```

### Verify & Failover Demo
```ios
! 1. On Router0 CLI:
show ip route
```
```bat
:: 2. On PC0 CMD (uses 2-hop top Serial path):
tracert 192.168.3.2
```
```ios
! 3. Break top link on Router0 CLI:
configure terminal
interface Serial2/0
shutdown
end
```
```bat
:: 4. On PC0 CMD (fails over to 3-hop bottom path):
tracert 192.168.3.2
```

---

## 5. Assignment 15 — VLSM Subnetting & Static Routing

### Build Steps
1. **Place devices:** 4 `PT-Router` (`Router0`–`Router3`), 4 `2960-24TT` Switches (`Switch0`–`Switch3`), 8 PCs (`PC0`–`PC7`).
2. **Wire:**
   - **LANs (Straight-Through):**
     - `Router0 (Fa0/0)` ↔ `Switch0 (Fa0/1)` | `Switch0 (Fa0/2, Fa0/3)` ↔ `PC0, PC1`
     - `Router1 (Fa0/0)` ↔ `Switch1 (Fa0/1)` | `Switch1 (Fa0/2, Fa0/3)` ↔ `PC2, PC3`
     - `Router2 (Fa0/0)` ↔ `Switch2 (Fa0/1)` | `Switch2 (Fa0/2, Fa0/3)` ↔ `PC4, PC5`
     - `Router3 (Fa0/0)` ↔ `Switch3 (Fa0/1)` | `Switch3 (Fa0/2, Fa0/3)` ↔ `PC6, PC7`
   - **WANs (Serial DCE — click first router first for clock):**
     - `Router0 (Se2/0)` ↔ `Router1 (Se2/0)`
     - `Router0 (Se3/0)` ↔ `Router2 (Se2/0)`
     - `Router1 (Se3/0)` ↔ `Router3 (Se2/0)`
     - `Router2 (Se3/0)` ↔ `Router3 (Se3/0)`

### PC IPs (Mask `255.255.255.224` for all)
| Devices | IPv4 Addresses | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- |
| `PC0`, `PC1` | `192.168.100.2`, `192.168.100.3` | `255.255.255.224` | `192.168.100.1` |
| `PC2`, `PC3` | `192.168.100.34`, `192.168.100.35` | `255.255.255.224` | `192.168.100.33` |
| `PC4`, `PC5` | `192.168.100.66`, `192.168.100.67` | `255.255.255.224` | `192.168.100.65` |
| `PC6`, `PC7` | `192.168.100.98`, `192.168.100.99` | `255.255.255.224` | `192.168.100.97` |

### `Router0` CLI
```ios
enable
configure terminal
hostname Router0
interface FastEthernet0/0
ip address 192.168.100.1 255.255.255.224
no shutdown
interface Serial2/0
ip address 192.168.100.129 255.255.255.252
clock rate 64000
no shutdown
interface Serial3/0
ip address 192.168.100.133 255.255.255.252
clock rate 64000
no shutdown
ip route 192.168.100.32 255.255.255.224 192.168.100.130
ip route 192.168.100.64 255.255.255.224 192.168.100.134
ip route 192.168.100.96 255.255.255.224 192.168.100.130
end
write memory
```

### `Router1` CLI
```ios
enable
configure terminal
hostname Router1
interface FastEthernet0/0
ip address 192.168.100.33 255.255.255.224
no shutdown
interface Serial2/0
ip address 192.168.100.130 255.255.255.252
no shutdown
interface Serial3/0
ip address 192.168.100.137 255.255.255.252
clock rate 64000
no shutdown
ip route 192.168.100.0 255.255.255.224 192.168.100.129
ip route 192.168.100.64 255.255.255.224 192.168.100.129
ip route 192.168.100.96 255.255.255.224 192.168.100.138
end
write memory
```

### `Router2` CLI
```ios
enable
configure terminal
hostname Router2
interface FastEthernet0/0
ip address 192.168.100.65 255.255.255.224
no shutdown
interface Serial2/0
ip address 192.168.100.134 255.255.255.252
no shutdown
interface Serial3/0
ip address 192.168.100.141 255.255.255.252
clock rate 64000
no shutdown
ip route 192.168.100.0 255.255.255.224 192.168.100.133
ip route 192.168.100.32 255.255.255.224 192.168.100.142
ip route 192.168.100.96 255.255.255.224 192.168.100.142
end
write memory
```

### `Router3` CLI
```ios
enable
configure terminal
hostname Router3
interface FastEthernet0/0
ip address 192.168.100.97 255.255.255.224
no shutdown
interface Serial2/0
ip address 192.168.100.138 255.255.255.252
no shutdown
interface Serial3/0
ip address 192.168.100.142 255.255.255.252
clock rate 64000
no shutdown
ip route 192.168.100.0 255.255.255.224 192.168.100.137
ip route 192.168.100.32 255.255.255.224 192.168.100.137
ip route 192.168.100.64 255.255.255.224 192.168.100.141
end
write memory
```

### Verify
```ios
! On Router0 CLI:
show ip route
```
```bat
:: On PC0 Command Prompt (click Fast Forward >> first):
ping 192.168.100.98
```
