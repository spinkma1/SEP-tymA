# Flight Log - User Guide

## Overview
Flight Log is a web application for tracking glider and towplane flights. It allows you to record flight takeoffs, monitor flights in progress, and generate flight reports.

## Getting Started
1. Start the application (backend server)
2. Open the application in your web browser
3. Use the navigation menu to access different features

## Features

### 1. Current Flights (Lety)
View all flights currently in the air:
- See takeoff time, aircraft registration, type, pilot, and task
- **Land Now**: Record landing with current time
- **Select Landing Time**: Choose a specific landing time

### 2. New Flight (Nový let)
Record a new flight takeoff. The form consists of the following sections:

#### Basic Information
- **Takeoff Time (Čas vzletu)**: Select the date and time of departure using the datetime picker
- **Task (Úloha)**: Enter the flight purpose or mission (e.g., training, competition, sightseeing)

#### Towplane (Vlečná) - Required
The towplane section is mandatory for all flights:

**Aircraft Selection:**
- **Type**: Choose between:
  - **Klubové** (Club): Select from registered club aircraft in the dropdown
  - **Soukromé** (Private/Guest): Enter guest aircraft details manually
    - **Immatriculation**: Registration mark (e.g., "OK-ABC")
    - **Type**: Aircraft model/type (e.g., "Cessna 172")

**Crew:**
- **Pilot**: 
  - **Člen klubu** (Club Member): Select from club members dropdown
  - **Host** (Guest): Enter guest pilot information:
    - First name (Jméno)
    - Last name (Příjmení)
    - Address: Street (Ulice), City (Město), Postal Code (PSČ), Country (Země)
- **Copilot**: 
  - Select from club members dropdown, or choose "Bez kopilota" (No copilot)
- **Note (Poznámka)**: Optional text field for additional flight remarks

#### Glider (Kluzák) - Optional
The glider section is optional (can be left empty for towplane-only flights):

**Aircraft Selection:**
- **Type**: Choose between:
  - **Klubové** (Club): Select from registered club gliders
  - **Soukromé** (Private/Guest): Enter guest glider details
  - **Žádné** (None): Leave glider section empty
- Same crew and note options as towplane

Click **Start** to record the takeoff. Both towplane and glider flights will be created and linked together.

### 3. Report
View flight history:
- See all completed flights with dates, aircraft, crew, and flight duration
- Flights are grouped by towplane-glider pairs
- **Download CSV**: Export flight data to CSV file

## Tips
- Glider flights are linked to their towplane flights
- You can land flights immediately or specify a custom landing time
- Flight duration is automatically calculated from takeoff to landing time
