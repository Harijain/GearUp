import { useEffect, useState } from "react";
import axios from "axios";
// import axios from "../../api/axios";

const CustomerDashboard = () => {
  const [bookings, setBookings] = useState([]);
  const [vehicles, setVehicles] = useState([]);
  const [centers, setCenters] = useState([]);
  const [showModal, setShowModal] = useState(false);

  const [selectedVehicle, setSelectedVehicle] = useState("");
  const [selectedCenter, setSelectedCenter] = useState("");
  const [bookingDate, setBookingDate] = useState("");
  const [pickupOption, setPickupOption] = useState("SELF_DROP");

  const token = localStorage.getItem("token");

  // Axios config
  const authConfig = {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  };

  // ================= FETCH BOOKINGS =================
  const fetchBookings = async () => {
    try {
      const response = await axios.get(
        "http://localhost:8080/api/bookings",
        authConfig
      );

      setBookings(response.data.data || []);
    } catch (error) {
      console.error("Failed to fetch bookings", error);
    }
  };

  // ================= FETCH VEHICLES =================
  const fetchVehicles = async () => {
    try {
      const response = await axios.get(
        "http://localhost:8080/api/vehicles",
        authConfig
      );

      setVehicles(response.data.data || []);
    } catch (error) {
      console.error("Failed to fetch vehicles", error);
    }
  };

  // ================= FETCH SERVICE CENTERS =================
  const fetchCenters = async () => {
    try {
      const response = await axios.get(
        "http://localhost:8080/api/service-centers/approved",
        authConfig
      );

      setCenters(response.data.data || []);
    } catch (error) {
      console.error("Failed to fetch centers", error);
    }
  };

  // ================= CREATE BOOKING =================
  const handleCreateBooking = async (e) => {
    e.preventDefault();

    try {
      await axios.post(
        "http://localhost:8080/api/bookings",
        {
          vehicleId: selectedVehicle,
          serviceCenterId: selectedCenter,
          bookingDate: bookingDate,
          pickupOption: pickupOption,
        },
        authConfig
      );

      setShowModal(false);
      fetchBookings();
    } catch (error) {
      alert("Failed to create booking");
    }
  };

  // ================= CANCEL BOOKING =================
  const handleCancel = async (id) => {
    try {
      await axios.put(
        `http://localhost:8080/api/bookings/${id}/cancel`,
        {},
        authConfig
      );

      fetchBookings();
    } catch (error) {
      alert("Failed to cancel booking");
    }
  };

  useEffect(() => {
    fetchBookings();
    fetchVehicles();
    fetchCenters();
  }, []);

  // ================= RENDER =================
  return (
    <div>
      <div className="flex justify-between items-center mb-6">
        <h2 className="text-2xl font-bold">My Bookings</h2>

        <button
          onClick={() => setShowModal(true)}
          className="bg-black text-white px-4 py-2 rounded-lg hover:bg-gray-800"
        >
          Create Booking
        </button>
      </div>

      {/* BOOKINGS GRID */}
      <div className="grid md:grid-cols-2 gap-6">
        {bookings.length === 0 ? (
          <p>No bookings found.</p>
        ) : (
          bookings.map((booking) => (
            <div
              key={booking.id}
              className="bg-white shadow-lg rounded-xl p-6 border hover:shadow-xl transition"
            >
              <div className="flex justify-between items-center mb-3">
                <h3 className="text-lg font-semibold">
                  Date: {booking.bookingDate}
                </h3>

                <span
                  className={`px-3 py-1 rounded-full text-sm font-medium ${
                    booking.status === "CREATED"
                      ? "bg-yellow-200 text-yellow-800"
                      : booking.status === "CONFIRMED"
                      ? "bg-blue-200 text-blue-800"
                      : booking.status === "COMPLETED"
                      ? "bg-green-200 text-green-800"
                      : booking.status === "CANCELLED"
                      ? "bg-red-200 text-red-800"
                      : "bg-gray-200 text-gray-800"
                  }`}
                >
                  {booking.status}
                </span>
              </div>

              <p className="text-gray-600 mb-1">
                Pickup: {booking.pickupOption}
              </p>

              {booking.status === "CREATED" && (
                <button
                  onClick={() => handleCancel(booking.id)}
                  className="mt-4 bg-red-600 text-white px-4 py-2 rounded-lg hover:bg-red-700"
                >
                  Cancel Booking
                </button>
              )}
            </div>
          ))
        )}
      </div>

      {/* CREATE BOOKING MODAL */}
      {showModal && (
        <div className="fixed inset-0 bg-black bg-opacity-40 flex justify-center items-center">
          <div className="bg-white p-6 rounded-xl w-full max-w-md">
            <h3 className="text-xl font-semibold mb-4">Create Booking</h3>

            <form onSubmit={handleCreateBooking} className="space-y-4">
              {/* Vehicle Select */}
              <select
                className="w-full border p-2 rounded"
                value={selectedVehicle}
                onChange={(e) => setSelectedVehicle(e.target.value)}
                required
              >
                <option value="">Select Vehicle</option>
                {vehicles.map((v) => (
                  <option key={v.id} value={v.id}>
                    {v.brand} {v.model}
                  </option>
                ))}
              </select>

              {/* Service Center Select */}
              <select
                className="w-full border p-2 rounded"
                value={selectedCenter}
                onChange={(e) => setSelectedCenter(e.target.value)}
                required
              >
                <option value="">Select Service Center</option>
                {centers.map((c) => (
                  <option key={c.id} value={c.id}>
                    {c.name} - {c.location}
                  </option>
                ))}
              </select>

              {/* Date */}
              <input
                type="date"
                className="w-full border p-2 rounded"
                value={bookingDate}
                onChange={(e) => setBookingDate(e.target.value)}
                required
              />

              {/* Pickup */}
              <select
                className="w-full border p-2 rounded"
                value={pickupOption}
                onChange={(e) => setPickupOption(e.target.value)}
              >
                <option value="SELF_DROP">Self Drop</option>
                <option value="PICKUP">Pickup</option>
              </select>

              <div className="flex justify-between mt-4">
                <button
                  type="button"
                  onClick={() => setShowModal(false)}
                  className="px-4 py-2 bg-gray-300 rounded"
                >
                  Cancel
                </button>

                <button
                  type="submit"
                  className="px-4 py-2 bg-black text-white rounded"
                >
                  Book
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default CustomerDashboard;