import Button from "./components/ui/Button";
import Input from "./components/ui/Input";
import Card from "./components/ui/Card";

function App() {
  return (
    <div className="min-h-screen bg-gray-100 flex items-center justify-center p-6">
      <Card className="w-full max-w-md space-y-4">
        <h1 className="text-2xl font-semibold text-gray-800">
          GearUP UI Test
        </h1>

        <Input label="Email" placeholder="Enter your email" />
        <Input label="Password" type="password" placeholder="Enter password" />

        <Button variant="primary">Primary Button</Button>
        <Button variant="secondary">Secondary</Button>
        <Button variant="danger">Delete</Button>
      </Card>
    </div>
  );
}

export default App;
