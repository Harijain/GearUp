import { useEffect, useState } from "react";
import axios from "../../api/axios";

const ServiceDashboard = () => {
  const [bookings, setBookings] = useState([]);

  // 🔹 Fetch Bookings for this Service Center
  const fetchBookings = async () => {
  try {
    // Try real API first
    const response = await axios.get(
      "http://localhost:8080/api/bookings/service-center/6990a97c5e4ec7d13892703b"
    );

    setBookings(response.data.data || response.data || []);
  } catch (error) {
    console.log("API failed, using demo data");

    // 🔥 DEMO DATA
    setBookings([
      {
        id: "1",
        bookingDate: "2026-03-01",
        status: "CREATED",
        pickupOption: "SELF_DROP",
      },
      {
        id: "2",
        bookingDate: "2026-03-05",
        status: "CONFIRMED",
        pickupOption: "PICKUP",
      },
      {
        id: "3",
        bookingDate: "2026-03-10",
        status: "COMPLETED",
        pickupOption: "SELF_DROP",
      },
    ]);
  }
};

  // 🔹 Confirm Booking
  const handleConfirm = async (id) => {
    try {
      await axios.put(`/api/bookings/${id}/confirm`);
      fetchBookings();
    } catch (error) {
      alert("Failed to confirm booking");
    }
  };

  // 🔹 Complete Booking
  const handleComplete = async (id) => {
    try {
      await axios.put(`/api/bookings/${id}/complete`);
      fetchBookings();
    } catch (error) {
      alert("Failed to complete booking");
    }
  };

  useEffect(() => {
    fetchBookings();
  }, []);

  return (
    <div>
      <h2 className="text-3xl font-bold mb-6">
        Service Center Bookings
      </h2>

      {bookings.length === 0 ? (
        <p>No bookings found.</p>
      ) : (
        <div className="grid md:grid-cols-2 gap-6">
          {bookings.map((booking) => (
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

              <p className="text-gray-600 mb-2">
                Pickup: {booking.pickupOption}
              </p>

              {booking.status === "CREATED" && (
                <button
                  onClick={() => handleConfirm(booking.id)}
                  className="mt-3 bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700"
                >
                  Confirm Booking
                </button>
              )}

              {booking.status === "CONFIRMED" && (
                <button
                  onClick={() => handleComplete(booking.id)}
                  className="mt-3 bg-green-600 text-white px-4 py-2 rounded-lg hover:bg-green-700"
                >
                  Mark as Completed
                </button>
              )}
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default ServiceDashboard;